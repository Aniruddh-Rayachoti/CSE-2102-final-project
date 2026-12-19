import unittest
from FlaskHttpExample import trial_division

class FlaskTest(unittest.TestCase):
    def test_division(self):
        self.assertEqual(trial_division(360), [2, 2, 2, 3, 3, 5])
        

if __name__ == '__main__':
    unittest.main()