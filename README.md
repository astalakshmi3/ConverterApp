# Converter Application

- A simple console-based Java application that converts the different converter type.

##  Multiple Conversion Tools
Three converters are integrated into the same program:
1. **Length Converter**
2. **Temperature Converter**
3. **Time Converter**

##  Each converter:
- Asks the user for input
- Performs a calculation
- Displays the result
- Shows the date and time when the conversion was completed

## Data Validation

The application includes **robust data validation** to prevent errors and unexpected crashes.

### Integer Input Validation
When the program asks for a menu choice or selection, only whole numbers are accepted.

###  Double Input Validation
Only numeric values are accepted for amounts, temperatures, and unit values.

###  No Negative Values (When Not Allowed)
For currency, time, and many unit systems, negative values are blocked.
