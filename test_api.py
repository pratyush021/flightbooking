
import requests
import json 

url = "http://localhost:8080/api/v1/airports?query=united"

try: 
    response = requests.get(url, timeout=10) 

    response.raise_for_status() 

    data = response.json() 

    print(json.dumps(data, indent=4)) 

except requests.exceptions.RequestException as e: 
    print(f"Request failed: {e}") 
