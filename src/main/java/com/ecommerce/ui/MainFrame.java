package com.ecommerce.ui;

import com.ecommerce.models.User;
import com.ecommerce.models.Product;
import com.ecommerce.service.UserService;
import com.ecommerce.service.WalletService;
import com.ecommerce.service.CartService;
import com.ecommerce.service.ProductService;
import com.ecommerce.ui.components.NavigationBar;
import com.ecommerce.ui.components.ProductCard;
import com.ecommerce.ui.UIConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.Timer;

/**
 * Dashboard frame for CoinCart - Product browsing with modern UI
 */
public class MainFrame extends JFrame {
    private User currentUser;
    private UserService userService;
    private WalletService walletService;
    private CartService cartService;
    
    private NavigationBar navigationBar;
    private JPanel contentPanel;
    private JTextField searchField;
    private JButton allButton;
    private JButton foodButton;
    private JButton groceryButton;
    private JButton electronicsButton;
    private JPanel productsGrid;
    private JScrollPane scrollPane;
    private JLabel walletLabel;
    
    public MainFrame(User user) {
        this.currentUser = user;
        this.userService = new UserService();
        this.walletService = new WalletService();
        this.cartService = new CartService();
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        updateWalletDisplay();
        updateCartCount();
        loadProducts();
        
        // Set up periodic refresh timer
        Timer refreshTimer = new Timer(5000, e -> {
            refreshWalletDisplay();
            refreshCartCount();
        });
        refreshTimer.start();
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("CoinCart - " + user.getName());
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(true);
        getContentPane().setBackground(UIConstants.BACKGROUND_GRAY);
    }
    
    private void initializeComponents() {
        // Navigation bar
        navigationBar = new NavigationBar(currentUser);
        
        // Content panel
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(UIConstants.BACKGROUND_GRAY);
        
        // Search field
        searchField = new JTextField("Search for products...");
        UIConstants.applyInputStyle(searchField);
        searchField.setPreferredSize(new Dimension(300, UIConstants.INPUT_HEIGHT));
        
        // Category filter buttons
        allButton = new JButton("All");
        UIConstants.applyPrimaryButtonStyle(allButton);
        
        foodButton = new JButton("Food");
        UIConstants.applySecondaryButtonStyle(foodButton);
        
        groceryButton = new JButton("Grocery");
        UIConstants.applySecondaryButtonStyle(groceryButton);
        
        electronicsButton = new JButton("Electronics");
        UIConstants.applySecondaryButtonStyle(electronicsButton);
        
        // Products grid with modern layout
        productsGrid = new JPanel();
        productsGrid.setLayout(new GridLayout(0, 4, UIConstants.PADDING_MEDIUM, UIConstants.PADDING_MEDIUM));
        productsGrid.setBackground(UIConstants.BACKGROUND_GRAY);
        
        // Scroll pane for products
        scrollPane = new JScrollPane(productsGrid);
        scrollPane.setBorder(null);
        scrollPane.setBackground(UIConstants.BACKGROUND_GRAY);
        scrollPane.getViewport().setBackground(UIConstants.BACKGROUND_GRAY);
    }
    
    private JButton createMenuButton(String text, String tooltip) {
        JButton button = new JButton(text);
        UIConstants.applyPrimaryButtonStyle(button);
        button.setPreferredSize(new Dimension(250, UIConstants.BUTTON_HEIGHT));
        button.setToolTipText(tooltip);
        
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(UIConstants.PRIMARY_BLUE_DARK);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(UIConstants.PRIMARY_BLUE);
            }
        });
        
        return button;
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Add navigation bar at top
        add(navigationBar, BorderLayout.NORTH);
        
        // Top panel - Search and filters
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(UIConstants.BACKGROUND_GRAY);
        topPanel.setBorder(BorderFactory.createEmptyBorder(UIConstants.PADDING_LARGE, UIConstants.PADDING_LARGE, UIConstants.PADDING_MEDIUM, UIConstants.PADDING_LARGE));
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        searchPanel.setBackground(UIConstants.BACKGROUND_GRAY);
        searchPanel.add(searchField);
        
        // Category filters panel
        JPanel filtersPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, UIConstants.PADDING_SMALL, 0));
        filtersPanel.setBackground(UIConstants.BACKGROUND_GRAY);
        filtersPanel.add(allButton);
        filtersPanel.add(foodButton);
        filtersPanel.add(groceryButton);
        filtersPanel.add(electronicsButton);
        
        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(filtersPanel, BorderLayout.CENTER);
        
        // Center panel - Products grid
        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        // Navigation bar listeners
        navigationBar.setProductsListener(e -> {}); // Already in products
        navigationBar.setGamesListener(e -> openQuizGameWindow());
        navigationBar.setCartListener(e -> openCartWindow());
        navigationBar.setUserListener(e -> openProfileWindow());
        
        // Search field listener
        searchField.addActionListener(e -> filterProducts());
        
        // Category filter buttons
        allButton.addActionListener(e -> filterByCategory("All"));
        foodButton.addActionListener(e -> filterByCategory("Food"));
        groceryButton.addActionListener(e -> filterByCategory("Grocery"));
        electronicsButton.addActionListener(e -> filterByCategory("Electronics"));
    }
    
    private void openProductsWindow() {
        SwingUtilities.invokeLater(() -> {
            ProductsFrame productsFrame = new ProductsFrame(currentUser);
            productsFrame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    refreshCartCount();
                }
            });
            productsFrame.setVisible(true);
        });
    }
    
    private void openCartWindow() {
        SwingUtilities.invokeLater(() -> {
            CartFrame cartFrame = new CartFrame(currentUser);
            cartFrame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    refreshCartCount();
                    refreshWalletDisplay();
                }
            });
            cartFrame.setVisible(true);
        });
    }
    
    private void openWalletWindow() {
        SwingUtilities.invokeLater(() -> {
            WalletFrame walletFrame = new WalletFrame(currentUser);
            walletFrame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    refreshWalletDisplay();
                }
            });
            walletFrame.setVisible(true);
        });
    }
    
    private void openOrdersWindow() {
        SwingUtilities.invokeLater(() -> {
            new OrdersFrame(currentUser).setVisible(true);
        });
    }
    
    private void openQuizGameWindow() {
        SwingUtilities.invokeLater(() -> {
            GamesFrame gamesFrame = new GamesFrame(currentUser);
            gamesFrame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    refreshWalletDisplay();
                }
            });
            gamesFrame.setVisible(true);
        });
    }
    
    private void openProfileWindow() {
        SwingUtilities.invokeLater(() -> {
            new ProfileFrame(currentUser).setVisible(true);
        });
    }
    
    private void logout() {
        int choice = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to logout?", 
            "Logout Confirmation", 
            JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            SwingUtilities.invokeLater(() -> {
                new LoginFrame().setVisible(true);
            });
        }
    }
    
    private void updateWalletDisplay() {
        try {
            double balance = walletService.getBalance(currentUser.getId());
            walletLabel.setText("$" + String.format("%.2f", balance));
            navigationBar.updateCoinCount(balance);
        } catch (Exception e) {
            walletLabel.setText("Error loading");
        }
    }
    
    private void updateCartCount() {
        try {
            int count = cartService.getTotalQuantity(currentUser.getId());
            navigationBar.updateCartCount(count);
        } catch (Exception e) {
            navigationBar.updateCartCount(0);
        }
    }
    
    public void refreshWalletDisplay() {
        updateWalletDisplay();
    }
    
    public void refreshCartCount() {
        updateCartCount();
    }
    
    private void loadProducts() {
        try {
            ProductService productService = new ProductService();
            List<Product> products = productService.getAllProducts();
            displayProducts(products);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading products: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void displayProducts(List<Product> products) {
        productsGrid.removeAll();
        
        for (Product product : products) {
            ProductCard card = new ProductCard(product);
            card.setAddToCartListener(e -> addToCart(product));
            productsGrid.add(card);
        }
        
        productsGrid.revalidate();
        productsGrid.repaint();
    }
    
    private void addToCart(Product product) {
        try {
            boolean success = cartService.addProduct(currentUser.getId(), product.getId(), 1);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    product.getName() + " added to cart!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                
                refreshCartCount();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to add product to cart!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error adding to cart: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void filterProducts() {
        String searchTerm = searchField.getText().trim().toLowerCase();
        
        try {
            ProductService productService = new ProductService();
            List<Product> allProducts = productService.getAllProducts();
            
            if (searchTerm.isEmpty()) {
                displayProducts(allProducts);
            } else {
                List<Product> filteredProducts = allProducts.stream()
                    .filter(p -> p.getName().toLowerCase().contains(searchTerm) ||
                               p.getDescription().toLowerCase().contains(searchTerm))
                    .collect(java.util.stream.Collectors.toList());
                displayProducts(filteredProducts);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error filtering products: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void filterByCategory(String category) {
        // Update button styles
        resetCategoryButtons();
        switch (category) {
            case "All":
                UIConstants.applyPrimaryButtonStyle(allButton);
                loadProducts();
                break;
            case "Food":
                UIConstants.applyPrimaryButtonStyle(foodButton);
                filterProductsByCategory("Food");
                break;
            case "Grocery":
                UIConstants.applyPrimaryButtonStyle(groceryButton);
                filterProductsByCategory("Grocery");
                break;
            case "Electronics":
                UIConstants.applyPrimaryButtonStyle(electronicsButton);
                filterProductsByCategory("Electronics");
                break;
        }
    }
    
    private void resetCategoryButtons() {
        UIConstants.applySecondaryButtonStyle(allButton);
        UIConstants.applySecondaryButtonStyle(foodButton);
        UIConstants.applySecondaryButtonStyle(groceryButton);
        UIConstants.applySecondaryButtonStyle(electronicsButton);
    }
    
    private void filterProductsByCategory(String category) {
        try {
            ProductService productService = new ProductService();
            List<Product> allProducts = productService.getAllProducts();
            List<Product> filteredProducts = allProducts.stream()
                .filter(p -> category.equals(p.getCategory()))
                .collect(java.util.stream.Collectors.toList());
            displayProducts(filteredProducts);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error filtering products: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
