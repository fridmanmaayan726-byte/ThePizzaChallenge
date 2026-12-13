package com.example.thepizzachallenge;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class GameActivity extends AppCompatActivity {

    // Toppings Container on Pizza Dough
    private FrameLayout layoutToppings;

    // Remaining Quantities for the 7 Ingredients (Each starts at 5)
    private int sauceQty = 5;
    private int mozzarellaQty = 5;
    private int pepperoniQty = 5;
    private int mushroomsQty = 5;
    private int basilQty = 5;
    private int olivesQty = 5;
    private int tomatoesQty = 5;

    // Quantity Text Views
    private TextView tvQtySauce;
    private TextView tvQtyMozzarella;
    private TextView tvQtyPepperoni;
    private TextView tvQtyMushrooms;
    private TextView tvQtyBasil;
    private TextView tvQtyOlives;
    private TextView tvQtyTomatoes;

    // Random generator for placing toppings inside the pizza dough area
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI Views
        layoutToppings = findViewById(R.id.layoutToppings);

        tvQtySauce = findViewById(R.id.tvQtySauce);
        tvQtyMozzarella = findViewById(R.id.tvQtyMozzarella);
        tvQtyPepperoni = findViewById(R.id.tvQtyPepperoni);
        tvQtyMushrooms = findViewById(R.id.tvQtyMushrooms);
        tvQtyBasil = findViewById(R.id.tvQtyBasil);
        tvQtyOlives = findViewById(R.id.tvQtyOlives);
        tvQtyTomatoes = findViewById(R.id.tvQtyTomatoes);

        LinearLayout btnSauce = findViewById(R.id.btnSauce);
        LinearLayout btnMozzarella = findViewById(R.id.btnMozzarella);
        LinearLayout btnPepperoni = findViewById(R.id.btnPepperoni);
        LinearLayout btnMushrooms = findViewById(R.id.btnMushrooms);
        LinearLayout btnBasil = findViewById(R.id.btnBasil);
        LinearLayout btnOlives = findViewById(R.id.btnOlives);
        LinearLayout btnTomatoes = findViewById(R.id.btnTomatoes);

        // Set Click Listeners for each Ingredient Button
        btnSauce.setOnClickListener(v -> useSauce());
        btnMozzarella.setOnClickListener(v -> useMozzarella());
        btnPepperoni.setOnClickListener(v -> usePepperoni());
        btnMushrooms.setOnClickListener(v -> useMushrooms());
        btnBasil.setOnClickListener(v -> useBasil());
        btnOlives.setOnClickListener(v -> useOlives());
        btnTomatoes.setOnClickListener(v -> useTomatoes());
    }

    // 1. Tomato Sauce
    private void useSauce() {
        if (sauceQty > 0) {
            sauceQty--;
            tvQtySauce.setText("x" + sauceQty);
            addSpreadToPizza(R.drawable.ic_sauce_spread, 130, "Tomato Sauce");
        } else {
            showOutOfStockMessage("Tomato Sauce");
        }
    }

    // 2. Mozzarella
    private void useMozzarella() {
        if (mozzarellaQty > 0) {
            mozzarellaQty--;
            tvQtyMozzarella.setText("x" + mozzarellaQty);
            addSpreadToPizza(R.drawable.ic_cheese_spread, 120, "Mozzarella");
        } else {
            showOutOfStockMessage("Mozzarella");
        }
    }

    // 3. Pepperoni
    private void usePepperoni() {
        if (pepperoniQty > 0) {
            pepperoniQty--;
            tvQtyPepperoni.setText("x" + pepperoniQty);
            addToppingToPizza(R.drawable.ic_ing_pepperoni, 36, "Pepperoni");
        } else {
            showOutOfStockMessage("Pepperoni");
        }
    }

    // 4. Mushrooms
    private void useMushrooms() {
        if (mushroomsQty > 0) {
            mushroomsQty--;
            tvQtyMushrooms.setText("x" + mushroomsQty);
            addToppingToPizza(R.drawable.ic_ing_mushroom, 36, "Mushrooms");
        } else {
            showOutOfStockMessage("Mushrooms");
        }
    }

    // 5. Basil
    private void useBasil() {
        if (basilQty > 0) {
            basilQty--;
            tvQtyBasil.setText("x" + basilQty);
            addToppingToPizza(R.drawable.ic_ing_basil, 34, "Basil");
        } else {
            showOutOfStockMessage("Basil");
        }
    }

    // 6. Olives
    private void useOlives() {
        if (olivesQty > 0) {
            olivesQty--;
            tvQtyOlives.setText("x" + olivesQty);
            addToppingToPizza(R.drawable.ic_ing_olives, 32, "Olives");
        } else {
            showOutOfStockMessage("Olives");
        }
    }

    // 7. Tomatoes
    private void useTomatoes() {
        if (tomatoesQty > 0) {
            tomatoesQty--;
            tvQtyTomatoes.setText("x" + tomatoesQty);
            addToppingToPizza(R.drawable.ic_ing_tomatoes, 36, "Tomatoes");
        } else {
            showOutOfStockMessage("Tomatoes");
        }
    }

    // Helper method to add spread layers (Sauce & Cheese) centered on the pizza dough
    private void addSpreadToPizza(int drawableId, int sizeDp, String ingredientName) {
        ImageView spreadView = new ImageView(this);
        spreadView.setImageResource(drawableId);
        spreadView.setTag(ingredientName);

        int sizePx = dpToPx(sizeDp);
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(sizePx, sizePx);
        params.gravity = Gravity.CENTER;
        spreadView.setLayoutParams(params);

        // Tap on spread layer to remove it from pizza
        spreadView.setOnClickListener(v -> removeIngredientFromPizza(v));

        layoutToppings.addView(spreadView);
    }

    // Helper method to add individual topping items inside the pizza area
    private void addToppingToPizza(int drawableId, int sizeDp, String ingredientName) {
        ImageView toppingView = new ImageView(this);
        toppingView.setImageResource(drawableId);
        toppingView.setTag(ingredientName);

        int sizePx = dpToPx(sizeDp);
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(sizePx, sizePx);

        // Calculate random position inside the 160dp x 160dp toppings container
        int containerSizePx = dpToPx(160);
        int maxMarginPx = containerSizePx - sizePx;

        if (maxMarginPx > 0) {
            params.leftMargin = random.nextInt(maxMarginPx);
            params.topMargin = random.nextInt(maxMarginPx);
        }

        toppingView.setLayoutParams(params);

        // Tap on topping item to remove it from pizza
        toppingView.setOnClickListener(v -> removeIngredientFromPizza(v));

        layoutToppings.addView(toppingView);
    }

    // Method to remove a tapped ingredient from the pizza and restore quantity
    private void removeIngredientFromPizza(View toppingView) {
        String ingredientName = (String) toppingView.getTag();
        if (ingredientName == null) return;

        // Remove the visual view from the pizza container
        layoutToppings.removeView(toppingView);

        // Restore quantity count (up to maximum 5)
        switch (ingredientName) {
            case "Tomato Sauce":
                if (sauceQty < 5) sauceQty++;
                tvQtySauce.setText("x" + sauceQty);
                break;
            case "Mozzarella":
                if (mozzarellaQty < 5) mozzarellaQty++;
                tvQtyMozzarella.setText("x" + mozzarellaQty);
                break;
            case "Pepperoni":
                if (pepperoniQty < 5) pepperoniQty++;
                tvQtyPepperoni.setText("x" + pepperoniQty);
                break;
            case "Mushrooms":
                if (mushroomsQty < 5) mushroomsQty++;
                tvQtyMushrooms.setText("x" + mushroomsQty);
                break;
            case "Basil":
                if (basilQty < 5) basilQty++;
                tvQtyBasil.setText("x" + basilQty);
                break;
            case "Olives":
                if (olivesQty < 5) olivesQty++;
                tvQtyOlives.setText("x" + olivesQty);
                break;
            case "Tomatoes":
                if (tomatoesQty < 5) tomatoesQty++;
                tvQtyTomatoes.setText("x" + tomatoesQty);
                break;
        }

        Toast.makeText(this, "Removed " + ingredientName, Toast.LENGTH_SHORT).show();
    }

    // Helper method to show message when an ingredient is empty
    private void showOutOfStockMessage(String ingredientName) {
        Toast.makeText(this, "No more " + ingredientName + " left! (0/5)", Toast.LENGTH_SHORT).show();
    }

    // Convert dp to pixels helper method
    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }
}
