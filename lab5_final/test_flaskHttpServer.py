import unittest

from lab5.flaskHttpServer import app, subscribers

class TestFlaskHttpServer(unittest.TestCase):
    def setUp(self):
        app.testing = True
        subscribers.clear()
        self.client = app.test_client()

    def test_add(self):
        answer = self.client.post(
            "/add-subscriber",
            json={"name": "Alice", "URI": "http://alice.example.com"},
        )

        self.assertEqual(subscribers, {"Alice": "http://alice.example.com"})

    def test_delete(self):
        subscribers["Alice"] = "http://alice.example.com"

        response = self.client.delete("/delete-subscriber", json={"name": "Alice"})

        self.assertNotIn("Alice", subscribers)

if __name__ == "__main__":
    unittest.main()