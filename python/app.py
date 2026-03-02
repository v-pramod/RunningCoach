#!/usr/bin/env python3
import os
from flask import Flask, request, jsonify
import fitdecode
from datetime import datetime

app = Flask(__name__)

def parse_fit_file(filepath):
    records = []
    session_data = {}
    
    try:
        with fitdecode.FitReader(filepath) as fit:
            for frame in fit:
                if isinstance(frame, fitdecode.FitDataMessage):
                    name = frame.name
                    
                    if name == 'record':
                        record = {}
                        for field in frame.fields:
                            record[field.name] = field.value
                        records.append(record)
                        
                    elif name == 'session':
                        for field in frame.fields:
                            session_data[field.name] = field.value
                            
    except Exception as e:
        return {'error': str(e)}
    
    if not records:
        return {'error': 'No records found'}
    
    # Calculate stats
    distances = [r.get('distance', 0) for r in records if r.get('distance')]
    total_distance = distances[-1] if distances else 0
    
    heart_rates = [r.get('heart_rate', 0) for r in records if r.get('heart_rate')]
    avg_hr = sum(heart_rates)/len(heart_rates) if heart_rates else 0
    max_hr = max(heart_rates) if heart_rates else 0
    
    altitudes = [r.get('altitude', 0) for r in records if r.get('altitude')]
    elev_gain = sum(max(0, altitudes[i]-altitudes[i-1]) for i in range(1,len(altitudes)))
    
    # Get first/last timestamps
    first_ts = records[0].get('timestamp')
    last_ts = records[-1].get('timestamp')
    
    if first_ts and last_ts:
        duration = (last_ts - first_ts).total_seconds()
    else:
        duration = len(records) * 1  # Estimate 1 sec per record
    
    pace = duration/(total_distance/1000) if total_distance > 0 else 0
    
    return {
        'success': True,
        'data': {
            'start_time': str(first_ts) if first_ts else None,
            'duration': duration,
            'distance': total_distance,
            'avg_pace': pace,
            'max_pace': pace * 0.8 if pace else 0,
            'avg_heart_rate': round(avg_hr),
            'max_heart_rate': max_hr,
            'elevation_gain': elev_gain,
            'records_count': len(records),
        },
        'session': session_data,
    }

@app.route('/parse', methods=['POST'])
def parse():
    if 'file' not in request.files:
        return jsonify({'error': 'No file'}), 400
    
    file = request.files['file']
    filepath = f'/tmp/{file.filename}'
    file.save(filepath)
    
    try:
        result = parse_fit_file(filepath)
        return jsonify(result)
    except Exception as e:
        return jsonify({'error': str(e)}), 500
    finally:
        if os.path.exists(filepath):
            os.remove(filepath)

@app.route('/health')
def health():
    return jsonify({'status': 'ok'})

if __name__ == '__main__':
    app.run(port=5000, host='0.0.0.0')
