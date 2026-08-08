import requests

response = requests.post(
    "http://127.0.0.1:5000/generate",
    json={
        "prompt": "Explain Artificial Intelligence"
    }
)

print("Status Code:", response.status_code)
print("Response:")
print(response.json())