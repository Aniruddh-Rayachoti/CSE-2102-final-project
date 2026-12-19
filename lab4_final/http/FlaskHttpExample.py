from flask import Flask, request, jsonify

##
# AI generated
#
def trial_division(n):
  factors = []
# Handle 2 separately
  while n % 2 == 0:
    factors.append(2)
    n //= 2
# Check odd numbers up to sqrt(n)
  p = 3
  while p * p <= n:
    while n % p == 0:
      factors.append(p)
      n //= p
    p += 2

  if n > 1:
    factors.append(n)
  return factors

#print(trial_division(360)) # [2, 2, 2, 3, 3, 5]

# Define the Flask app
app = Flask(__name__)

def home():
  return "Hello from Flask!"

@app.route('/', methods=['GET'])
def root():
  print(f"Hello at the root")
  return jsonify({'main endpoint':'Ack'})

@app.route('/greeting', methods=['GET'])
def greeting():
  data = request.json
  name = data.get('name')
  return jsonify({'message': f'Hello {name}'})

# Windows> curl.exe -X POST -H "Content-Type: application/json" -d "{\"name\":\"Alice\",\"address\":\"Wonderland\"}" http://localhost:5000/submit
@app.route('/submit', methods=['POST'])
def submit():
  data = request.json
  name = data.get('name')
  address = data.get('address')
  print(f"You entered: Name={name}, Address={address}")
  return jsonify({'message': f'You sent name: {name} and address: {address}'})

@app.route('/submit_number', methods=['POST'])
def submit_number():
  data = request.json
  number = data.get('inINT')
  return jsonify({'message': f'{trial_division(number)}'})

if __name__ == '__main__':
  app.run(host='0.0.0.0', port=5000, debug=True)

