package com.example.thepizzachallenge;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class GameActivity extends AppCompatActivity {

    // Toppings Container on Pizza Dough
    private FrameLayout layoutToppings;

    // Generated Order Views & Variables
    private TextView tvOrderItem1;
    private TextView tvOrderItem2;
    private TextView tvOrderItem3;
    private final String[] orderIngredients = new String[3];
    private final int[] orderQuantities = new int[3];

    // Timer & Score Views & Logic
    private TextView tvTimer;
    private TextView tvScoreValue;
    private CountDownTimer countDownTimer;
    private static final long GAME_DURATION_MS = 30 * 1000; // 30 Seconds
    private boolean isGameOver = false;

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
        tvTimer = findViewById(R.id.tvTimer);
        tvScoreValue = findViewById(R.id.tvScoreValue);

        tvOrderItem1 = findViewById(R.id.tvOrderItem1);
        tvOrderItem2 = findViewById(R.id.tvOrderItem2);
        tvOrderItem3 = findViewById(R.id.tvOrderItem3);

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

        // Generate a new random order
        generateRandomOrder();

        // Start 30-second countdown timer
        startTimer();
    }

    // Helper method to generate a random order with 3 distinct ingredients and quantities between 1 and 5
    private void generateRandomOrder() {
        String[] allIngredients = {
            "Tomato Sauce", "Mozzarella", "Pepperoni",
            "Mushrooms", "Basil", "Olives", "Tomatoes"
        };

        List<String> ingredientList = new ArrayList<>(Arrays.asList(allIngredients));
        Collections.shuffle(ingredientList, random);

        for (int i = 0; i < 3; i++) {
            orderIngredients[i] = ingredientList.get(i);
            orderQuantities[i] = random.nextInt(5) + 1;
        }

        tvOrderItem1.setText(orderIngredients[0] + ": " + orderQuantities[0]);
        tvOrderItem2.setText(orderIngredients[1] + ": " + orderQuantities[1]);
        tvOrderItem3.setText(orderIngredients[2] + ": " + orderQuantities[2]);
    }

    // 1. Tomato Sauce
    private void useSauce() {
        if (isGameOver) return;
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
        if (isGameOver) return;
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
        if (isGameOver) return;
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
        if (isGameOver) return;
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
        if (isGameOver) return;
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
        if (isGameOver) return;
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
        if (isGameOver) return;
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
        if (isGameOver) return;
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

    // Calculate final score when game ends based on target order vs actual placed ingredients
    private int calculateScore() {
        String[] allIngredients = {
            "Tomato Sauce", "Mozzarella", "Pepperoni",
            "Mushrooms", "Basil", "Olives", "Tomatoes"
        };

        int totalPenalty = 0;

        for (String ingredient : allIngredients) {
            int targetQty = 0;
            for (int i = 0; i < 3; i++) {
                if (ingredient.equals(orderIngredients[i])) {
                    targetQty = orderQuantities[i];
                    break;
                }
            }

            int actualQty = countPlacedIngredient(ingredient);
            int difference = Math.abs(actualQty - targetQty);
            totalPenalty += difference * 10;
        }

        int finalScore = 100 - totalPenalty;
        return Math.max(0, finalScore);
    }

    // Helper method to count how many instances of an ingredient are currently on the pizza
    private int countPlacedIngredient(String ingredientName) {
        int count = 0;
        int childCount = layoutToppings.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = layoutToppings.getChildAt(i);
            if (ingredientName.equals(child.getTag())) {
                count++;
            }
        }
        return count;
    }

    // Start 30-second countdown timer
    private void startTimer() {
        isGameOver = false;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        countDownTimer = new CountDownTimer(GAME_DURATION_MS, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long totalSeconds = (millisUntilFinished + 500) / 1000;
                long minutes = totalSeconds / 60;
                long seconds = totalSeconds % 60;
                tvTimer.setText(String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds));
            }

            @Override
            public void onFinish() {
                if (isGameOver) return;
                isGameOver = true;
                tvTimer.setText(R.string.timer_finished);

                int score = calculateScore();
                tvScoreValue.setText(String.valueOf(score));

                Intent intent = new Intent(GameActivity.this, ResultsActivity.class);
                intent.putExtra("SCORE", score);
                startActivity(intent);
                finish();
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
