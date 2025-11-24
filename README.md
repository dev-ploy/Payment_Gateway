# Payment Gateway Integration

A Spring Boot application demonstrating PayPal payment gateway integration with a simple web interface.

## Features

- PayPal payment processing
- Real-time payment status updates
- Success and cancellation handling
- RESTful API endpoints
- Responsive web interface

## Technologies Used

- **Backend:** Spring Boot 4.0.0
- **Payment Gateway:** PayPal REST API SDK (v1.14.0)
- **Build Tool:** Maven
- **Java Version:** 17
- **Frontend:** HTML, CSS, JavaScript

## Project Structure

```
demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java          # Main application class
│   │   │   ├── config/
│   │   │   │   └── PayPalConfig.java         # PayPal configuration
│   │   │   ├── controller/
│   │   │   │   ├── PayPalController.java     # Payment endpoints
│   │   │   │   └── WebController.java        # Web page controller
│   │   │   └── service/
│   │   │       └── PayPalService.java        # Payment processing logic
│   │   └── resources/
│   │       ├── application.properties        # Application configuration
│   │       └── templates/
│   │           └── payment.html              # Payment interface
│   └── test/
└── pom.xml                                   # Maven dependencies
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- PayPal Developer Account ([Sign up here](https://developer.paypal.com/))

## Configuration

1. **Get PayPal Credentials:**
   - Go to [PayPal Developer Dashboard](https://developer.paypal.com/developer/applications)
   - Create a new app to get your Client ID and Secret
   - Use Sandbox credentials for testing

2. **Configure Application:**
   
   Update `src/main/resources/application.properties`:
   ```properties
   paypal.client.id=YOUR_CLIENT_ID
   paypal.client.secret=YOUR_CLIENT_SECRET
   paypal.mode=sandbox
   ```

   > ⚠️ **Security Note:** Never commit real credentials to version control. Use environment variables in production.

## Installation & Running

1. **Clone the repository:**
   ```bash
   git clone https://github.com/dev-ploy/Payment_Gateway.git
   cd Payment_Gateway/demo
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application:**
   - Open browser: `http://localhost:8080/payments/`
   - Enter amount and click "Pay with PayPal"

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/payments/` | Load payment page |
| POST | `/payments/pay?amount={amount}` | Initiate PayPal payment |
| GET | `/payments/success?paymentId={id}&payerId={id}` | Payment success callback |
| GET | `/payments/cancel` | Payment cancellation callback |

## Usage Example

1. Navigate to `http://localhost:8080/payments/`
2. Enter payment amount (USD)
3. Click "Pay with PayPal"
4. You'll be redirected to PayPal's sandbox environment
5. Login with sandbox test account
6. Complete the payment
7. Redirected back with success/failure message

## Testing

Use PayPal sandbox test accounts for testing:
- Create test accounts in [PayPal Sandbox](https://developer.paypal.com/developer/accounts/)
- Use test credentials for payments

## Built With

- [Spring Boot](https://spring.boot.org/) - Application framework
- [PayPal REST SDK](https://github.com/paypal/PayPal-Java-SDK) - Payment processing
- [Maven](https://maven.apache.org/) - Dependency management

## License

This project is open source and available for educational purposes.

## Author

**dev-ploy**

## Support

For issues and questions:
- Open an issue on [GitHub](https://github.com/dev-ploy/Payment_Gateway/issues)
- Check [PayPal Developer Documentation](https://developer.paypal.com/docs/)

---

⭐ If you find this project helpful, please give it a star!
