# CoinCart - Shop, Play, Save with Coins! 🛒🎮💰

A modern Java Swing application that combines e-commerce shopping with gamification through coin-based rewards.

## ✨ Features

### 🏠 **Login Page**
- Modern UI with "CoinCart – Shop, Play, Save with Coins!" branding
- Three action buttons: Login, Sign Up, Demo
- Hint text: "Use any email and password (min 6 chars)"
- Orange/gold accent colors for modern look

### 🛍️ **Product Dashboard**
- Search bar: "Search for products..."
- Category filters: All, Food, Grocery, Electronics
- Product grid layout with modern cards
- Navigation bar with user name and coin count
- Real-time product browsing

### 🎮 **Quiz Game**
- Title: "CoinCart Games – Quiz Challenge"
- Instruction panel with 4 clear rules:
  1. Answer 5 multiple-choice questions
  2. Earn 20 coins per correct answer
  3. Coins auto-added to wallet
  4. Use coins for discounts
- "Start Playing" button
- Interactive quiz with score display

### 🛒 **Shopping Cart**
- Header: "Cart – Username"
- Product list with quantities and prices
- "Use Max" button for coins
- Coin discount display
- "Proceed to Checkout" button with highlighted color

### ✅ **Order Confirmation**
- Success message: "Order Placed Successfully! Thank you for shopping with CoinCart."
- Two action buttons:
  - "Continue Shopping"
  - "Play Games Earn Coins"

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher
- MySQL database (optional - can run in demo mode)

### Installation

1. **Clone or download this repository**
2. **Navigate to the project directory**
3. **Compile the application:**
   ```bash
   javac -cp "lib/*" -d "bin" -sourcepath "src/main/java" src/main/java/com/ecommerce/*.java src/main/java/com/ecommerce/**/*.java
   ```
4. **Run the application:**
   ```bash
   java -cp "bin;lib/*" com.ecommerce.ECommerceApplication
   ```

### Demo Mode
The application can run without a database connection in demo mode. Simply click the "Demo" button on the login page to explore all features.

## 🏗️ Project Structure

```
CoinCartApp/
├── src/main/java/com/ecommerce/
│   ├── ECommerceApplication.java          # Main application launcher
│   ├── ui/                                # User Interface classes
│   │   ├── LoginFrame.java               # Login page
│   │   ├── MainFrame.java                # Product dashboard
│   │   ├── QuizGameFrame.java            # Quiz game
│   │   ├── CartFrame.java                # Shopping cart
│   │   ├── OrderConfirmation.java        # Order success screen
│   │   └── components/                   # UI components
│   ├── models/                           # Data models
│   ├── service/                          # Business logic
│   └── dao/                              # Data access objects
├── lib/                                  # External libraries
└── database.sql                          # Database schema
```

## 🎨 UI Design Specifications

### Color Scheme
- **Primary Blue**: #3B82F6
- **Success Green**: #22C55E
- **Warning Orange**: #F97316
- **Background Gray**: #F9FAFB
- **Text Primary**: #111827

### Typography
- **Font Family**: Segoe UI
- **Headings**: Bold, 24-32px
- **Body Text**: Regular, 14px
- **Buttons**: Bold, 14-16px

### Layout
- **BorderLayout** for main containers
- **GridLayout** for product grids
- **FlowLayout** for button groups
- **BoxLayout** for vertical arrangements

## 🛠️ Technical Details

### Key Classes
- **ECommerceApplication**: Main entry point
- **LoginFrame**: Authentication interface
- **MainFrame**: Product browsing dashboard
- **QuizGameFrame**: Gamification system
- **CartFrame**: Shopping cart management
- **OrderConfirmation**: Success screen

### Features Implemented
- ✅ Modern UI with consistent styling
- ✅ Product search and filtering
- ✅ Quiz game with coin rewards
- ✅ Shopping cart with coin discounts
- ✅ Order confirmation flow
- ✅ Navigation between screens
- ✅ Demo mode for testing

## 🎯 Usage Instructions

1. **Start the application** - Run ECommerceApplication.java
2. **Login** - Use "Demo" button or create account with any email/password
3. **Browse Products** - Search and filter products by category
4. **Play Games** - Earn coins by answering quiz questions
5. **Shop** - Add items to cart and use coins for discounts
6. **Checkout** - Complete your order and see confirmation

## 🔧 Customization

The application is designed with modular components that can be easily customized:

- **UIConstants.java**: Centralized styling and colors
- **Component classes**: Reusable UI elements
- **Service classes**: Business logic separation
- **Model classes**: Data structure definitions

## 📝 Notes

- The application runs in demo mode by default (no database required)
- All UI components follow modern design principles
- The codebase is structured for easy maintenance and extension
- Coin system provides gamification and user engagement

## 🎉 Enjoy Shopping with CoinCart!

Experience the future of e-commerce with gamification, modern UI, and seamless user experience!
