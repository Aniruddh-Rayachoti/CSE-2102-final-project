import httpx

#url = "https://cautious-doodle-pjpjx694jxvcr944-5000.app.github.dev/"

url = "http://localhost:5000"
response = httpx.get(url)
print(response.status_code)
print(response)



response = httpx.get(url)
print(response.status_code)
print(response.text)

mydata = {
    "text": "Hello Phil!",
    "param2": "Making a POST request",
    "body": "my own value",
    "name": "Alice",
    "address": "Wonderland",
    "inINT": 360

}

# A POST request to the API
response = httpx.post(url + "/submit", json=mydata)
response2 = httpx.post(url + "/submit_number", json=mydata)

# Print the response
print(response.status_code)
print(response.text)
print(response2.status_code)
print(response2.text)

