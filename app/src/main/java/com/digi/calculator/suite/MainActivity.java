package com.digi.calculator.suite;

import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private LinearLayout root, content, topBar;
    private SharedPreferences prefs;
    private final int purple = 0xFF7057E8;
    private final List<String> history = new ArrayList<>();
    private String currentTool = "Home";
    private boolean darkMode = false;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("digi_settings", MODE_PRIVATE);
        darkMode = prefs.getBoolean("dark", false);
        AppCompatDelegate.setDefaultNightMode(darkMode ?
                AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        getWindow().setStatusBarColor(getColor(android.R.color.transparent));
        getWindow().setNavigationBarColor(getColor(android.R.color.transparent));
        showHome();
    }

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private int color(int light, int dark) { return darkMode ? dark : light; }
    private int surface() { return color(0xFFFFFFFF, 0xFF191922); }
    private int background() { return color(0xFFF6F5FA, 0xFF101016); }
    private int textColor() { return color(0xFF20202A, 0xFFF5F3FA); }
    private int muted() { return color(0xFF777583, 0xFFAAA7B5); }

    private void base(String title, boolean back) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(background());
        setContentView(root);

        topBar = new LinearLayout(this);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(dp(20), dp(12), dp(20), dp(12));
        root.addView(topBar, new LinearLayout.LayoutParams(-1, dp(64)));

        if (back) {
            TextView b = new TextView(this);
            b.setText("‹");
            b.setTextSize(34);
            b.setTextColor(textColor());
            b.setGravity(Gravity.CENTER);
            topBar.addView(b, new LinearLayout.LayoutParams(dp(42), -1));
            b.setOnClickListener(v -> showHome());
        }
        TextView t = new TextView(this);
        t.setText(title);
        t.setTextSize(22);
        t.setTextColor(textColor());
        t.setTypeface(null, Typeface.BOLD);
        topBar.addView(t, new LinearLayout.LayoutParams(0, -2, 1));
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(20), dp(8), dp(20), dp(24));
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
    }

    private TextView label(String s, float size, boolean bold, int c) {
        TextView v = new TextView(this);
        v.setText(s); v.setTextSize(size); v.setTextColor(c);
        if (bold) v.setTypeface(null, Typeface.BOLD);
        return v;
    }

    private MaterialCardView card() {
        MaterialCardView c = new MaterialCardView(this);
        c.setRadius(dp(18));
        c.setCardElevation(0);
        c.setCardBackgroundColor(surface());
        c.setStrokeWidth(dp(1));
        c.setStrokeColor(color(0xFFEAE8F0, 0xFF302E3A));
        return c;
    }

    private MaterialButton button(String text, Runnable action) {
        MaterialButton b = new MaterialButton(this);
        b.setText(text);
        b.setAllCaps(false);
        b.setTextSize(14);
        b.setCornerRadius(dp(14));
        b.setInsetTop(0); b.setInsetBottom(0);
        b.setOnClickListener(v -> action.run());
        return b;
    }

    private void showHome() {
        currentTool = "Home";
        base("Digi", false);
        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(20), dp(20), dp(20), dp(20));
        hero.setBackgroundColor(purple);
        TextView hello = label("Everyday calculations.", 22, true, 0xFFFFFFFF);
        hero.addView(hello);
        TextView sub = label("Simple tools. Smart results.", 14, false, 0xFFEAE5FF);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = dp(6); hero.addView(sub, sp);
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(-1, -2);
        hp.bottomMargin = dp(22); content.addView(hero, hp);

        TextView section = label("CALCULATORS", 12, true, muted());
        section.setLetterSpacing(0.08f);
        content.addView(section);
        String[][] tools = {
            {"Basic calculator", "Everyday arithmetic", "＋"},
            {"Scientific calculator", "Advanced math functions", "ƒ"},
            {"Percentage", "Find a percentage or change", "%"},
            {"EMI calculator", "Monthly loan payments", "₹"},
            {"GST calculator", "Add or remove GST", "GST"},
            {"Discount calculator", "Sale price and savings", "↓"},
            {"Simple interest", "Interest on principal", "SI"},
            {"Compound interest", "Growth over time", "CI"},
            {"Age calculator", "Calculate exact age", "⌁"},
            {"Unit converter", "Length, weight and temperature", "⇄"}
        };
        for (String[] item : tools) {
            MaterialCardView c = card();
            LinearLayout row = new LinearLayout(this);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(14), dp(12), dp(14), dp(12));
            TextView glyph = label(item[2], 19, true, purple);
            glyph.setGravity(Gravity.CENTER);
            glyph.setBackgroundColor(color(0xFFF0EDFF, 0xFF302A48));
            row.addView(glyph, new LinearLayout.LayoutParams(dp(46), dp(46)));
            LinearLayout words = new LinearLayout(this);
            words.setOrientation(LinearLayout.VERTICAL);
            words.setPadding(dp(12), 0, 0, 0);
            words.addView(label(item[0], 15, true, textColor()));
            words.addView(label(item[1], 12, false, muted()));
            row.addView(words, new LinearLayout.LayoutParams(0, -2, 1));
            TextView arrow = label("›", 26, false, muted());
            row.addView(arrow);
            c.addView(row);
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
            cp.topMargin = dp(10);
            content.addView(c, cp);
            c.setOnClickListener(v -> openTool(item[0]));
        }
        LinearLayout bottom = new LinearLayout(this);
        bottom.setGravity(Gravity.CENTER_VERTICAL);
        bottom.setPadding(0, dp(18), 0, dp(4));
        bottom.addView(button("History", this::showHistory), new LinearLayout.LayoutParams(0, dp(48), 1));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(0, dp(48), 1);
        bp.leftMargin = dp(10);
        bottom.addView(button(darkMode ? "Light theme" : "Dark theme", this::toggleTheme), bp);
        content.addView(bottom);
        content.addView(label("Digi  •  Version 1.0", 11, false, muted()));
    }

    private void toggleTheme() {
        darkMode = !darkMode;
        prefs.edit().putBoolean("dark", darkMode).apply();
        AppCompatDelegate.setDefaultNightMode(darkMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        showHome();
    }

    private void openTool(String tool) {
        currentTool = tool;
        switch (tool) {
            case "Basic calculator": showCalculator(false); break;
            case "Scientific calculator": showCalculator(true); break;
            case "Percentage": showPercentage(); break;
            case "EMI calculator": showEmi(); break;
            case "GST calculator": showGst(); break;
            case "Discount calculator": showDiscount(); break;
            case "Simple interest": showInterest(false); break;
            case "Compound interest": showInterest(true); break;
            case "Age calculator": showAge(); break;
            case "Unit converter": showConverter(); break;
        }
    }

    private TextInputEditText input(String hint) {
        TextInputLayout box = new TextInputLayout(this);
        box.setHint(hint);
        box.setBoxBackgroundMode(TextInputLayout.BOX_BACKGROUND_OUTLINE);
        box.setBoxCornerRadii(dp(12), dp(12), dp(12), dp(12));
        TextInputEditText e = new TextInputEditText(box.getContext());
        e.setSingleLine(true);
        e.setInputType(8194);
        box.addView(e);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(10);
        content.addView(box, p);
        return e;
    }

    private double val(TextInputEditText e) {
        String s = e.getText() == null ? "" : e.getText().toString().trim();
        if (s.isEmpty()) throw new IllegalArgumentException("Please fill in all fields.");
        double d = Double.parseDouble(s);
        if (!Double.isFinite(d)) throw new IllegalArgumentException("Enter a valid number.");
        return d;
    }

    private void result(String title, String value, String detail) {
        MaterialCardView c = card();
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(16), dp(18), dp(16));
        box.addView(label(title.toUpperCase(Locale.US), 11, true, muted()));
        TextView v = label(value, 28, true, purple);
        LinearLayout.LayoutParams vp = new LinearLayout.LayoutParams(-1, -2);
        vp.topMargin = dp(7); box.addView(v, vp);
        if (detail != null && !detail.isEmpty()) {
            TextView d = label(detail, 13, false, muted());
            LinearLayout.LayoutParams dp2 = new LinearLayout.LayoutParams(-1, -2);
            dp2.topMargin = dp(6); box.addView(d, dp2);
        }
        c.addView(box);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(16); content.addView(c, p);
    }

    private void calculateButton(String caption, Runnable action) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(52));
        p.topMargin = dp(16);
        MaterialButton b = button(caption, action);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(purple));
        b.setTextColor(0xFFFFFFFF);
        content.addView(b, p);
    }

    private void safe(Runnable r) {
        try { r.run(); }
        catch (Exception e) { Toast.makeText(this, e.getMessage() == null ? "Please check your inputs." : e.getMessage(), Toast.LENGTH_LONG).show(); }
    }

    private String fmt(double n) {
        if (!Double.isFinite(n)) throw new IllegalArgumentException("Result is outside the supported range.");
        if (Math.abs(n) < 1e-10) n = 0;
        return new DecimalFormat("#,##0.####").format(n);
    }

    private void addHistory(String expression, String answer) {
        history.add(0, expression + " = " + answer);
        if (history.size() > 30) history.remove(history.size()-1);
        prefs.edit().putString("history", String.join("\n", history)).apply();
    }

    private void showHistory() {
        base("Calculation history", true);
        String raw = prefs.getString("history", "");
        if (raw.isEmpty()) content.addView(label("Your calculations will appear here.", 14, false, muted()));
        else {
            for (String line : raw.split("\n")) {
                TextView t = label(line, 15, false, textColor());
                t.setPadding(0, dp(14), 0, dp(14));
                content.addView(t);
            }
            calculateButton("Clear history", () -> { prefs.edit().remove("history").apply(); showHistory(); });
        }
    }

    private void showCalculator(boolean scientific) {
        base(scientific ? "Scientific calculator" : "Calculator", true);
        final StringBuilder expr = new StringBuilder();
        TextView display = label("0", 34, true, textColor());
        display.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        display.setPadding(dp(12), dp(24), dp(12), dp(24));
        content.addView(display, new LinearLayout.LayoutParams(-1, dp(100)));
        TextView small = label(scientific ? "Degrees • sin, cos, tan, log, √" : "Quick and simple calculations", 12, false, muted());
        content.addView(small);
        String[][] keys = scientific
          ? new String[][]{{"sin","cos","tan","⌫"},{"log","ln","√","÷"},{"7","8","9","×"},{"4","5","6","−"},{"1","2","3","+"},{"(", "0",")","="},{"π","^","AC","."}}
          : new String[][]{{"AC","⌫","%","÷"},{"7","8","9","×"},{"4","5","6","−"},{"1","2","3","+"},{"00","0",".","="}};
        for (String[] line : keys) {
            LinearLayout row = new LinearLayout(this);
            LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1, dp(58));
            rp.topMargin = dp(8);
            content.addView(row, rp);
            for (String k : line) {
                MaterialButton b = new MaterialButton(this);
                b.setText(k); b.setAllCaps(false); b.setTextSize(17);
                b.setCornerRadius(dp(15)); b.setInsetTop(0); b.setInsetBottom(0);
                boolean special = k.equals("=") || k.equals("AC") || k.equals("⌫");
                b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(k.equals("=") ? purple : color(0xFFEDEAF5, 0xFF292733)));
                b.setTextColor(k.equals("=") ? 0xFFFFFFFF : textColor());
                LinearLayout.LayoutParams kp = new LinearLayout.LayoutParams(0, -1, 1);
                kp.leftMargin = dp(3); kp.rightMargin = dp(3);
                row.addView(b, kp);
                b.setOnClickListener(v -> {
                    if (k.equals("AC")) { expr.setLength(0); display.setText("0"); return; }
                    if (k.equals("⌫")) { if (expr.length()>0) expr.deleteCharAt(expr.length()-1); display.setText(expr.length()==0?"0":expr.toString()); return; }
                    if (k.equals("=")) {
                        safe(() -> {
                            String before = expr.toString();
                            double answer = new ExpressionParser(before).parse();
                            String out = fmt(answer);
                            display.setText(out); expr.setLength(0); expr.append(out.replace(",", ""));
                            addHistory(before, out);
                        }); return;
                    }
                    String token = k;
                    if (k.equals("×")) token="*";
                    if (k.equals("÷")) token="/";
                    if (k.equals("−")) token="-";
                    if (k.equals("π")) token=String.valueOf(Math.PI);
                    if (k.equals("√") || k.equals("sin") || k.equals("cos") || k.equals("tan") || k.equals("log") || k.equals("ln")) token = k + "(";
                    if (k.equals("%")) token="/100";
                    expr.append(token);
                    display.setText(expr.toString());
                });
            }
        }
    }

    // Recursive-descent expression evaluator. Trigonometric functions use degrees.
    private static class ExpressionParser {
        private final String s; private int pos = -1, ch;
        ExpressionParser(String s) { this.s = s.replace("×","*").replace("÷","/").replace("−","-").replace("√","sqrt").replace(" ",""); }
        void next() { ch = (++pos < s.length()) ? s.charAt(pos) : -1; }
        boolean eat(int c) { while (ch==' ') next(); if (ch==c) { next(); return true; } return false; }
        double parse() { next(); double x = expression(); if (pos < s.length()) throw new IllegalArgumentException("Invalid expression."); return x; }
        double expression() { double x=term(); for (;;) { if(eat('+')) x+=term(); else if(eat('-')) x-=term(); else return x; } }
        double term() { double x=factor(); for (;;) { if(eat('*')) x*=factor(); else if(eat('/')) { double d=factor(); if(d==0) throw new IllegalArgumentException("Cannot divide by zero."); x/=d; } else return x; } }
        double factor() {
            if(eat('+')) return factor();
            if(eat('-')) return -factor();
            double x;
            int start=pos;
            if(eat('(')) { x=expression(); if(!eat(')')) throw new IllegalArgumentException("Missing closing bracket."); }
            else if((ch>='0'&&ch<='9')||ch=='.') {
                while((ch>='0'&&ch<='9')||ch=='.') next();
                x=Double.parseDouble(s.substring(start,pos));
            } else if(ch>='a'&&ch<='z') {
                while(ch>='a'&&ch<='z') next();
                String fn=s.substring(start,pos);
                if(fn.equals("pi")) x=Math.PI;
                else if(fn.equals("e")) x=Math.E;
                else {
                    if(!eat('(')) throw new IllegalArgumentException("Function needs parentheses.");
                    double a=expression(); if(!eat(')')) throw new IllegalArgumentException("Missing closing bracket.");
                    switch(fn) {
                        case "sin": x=Math.sin(Math.toRadians(a)); break;
                        case "cos": x=Math.cos(Math.toRadians(a)); break;
                        case "tan": x=Math.tan(Math.toRadians(a)); break;
                        case "sqrt": case "√": if(a<0) throw new IllegalArgumentException("Square root needs a non-negative value."); x=Math.sqrt(a); break;
                        case "log": if(a<=0) throw new IllegalArgumentException("Log requires a positive value."); x=Math.log10(a); break;
                        case "ln": if(a<=0) throw new IllegalArgumentException("ln requires a positive value."); x=Math.log(a); break;
                        default: throw new IllegalArgumentException("Unknown function: "+fn);
                    }
                }
            } else throw new IllegalArgumentException("Incomplete expression.");
            if(eat('^')) x=Math.pow(x,factor());
            return x;
        }
    }

    private void showPercentage() {
        base("Percentage calculator", true);
        TextInputEditText amount=input("Amount");
        TextInputEditText percent=input("Percentage (%)");
        calculateButton("Calculate", () -> safe(() -> {
            double a=val(amount), p=val(percent), r=a*p/100;
            result("Percentage", fmt(r), fmt(p)+"% of "+fmt(a));
        }));
    }

    private void showEmi() {
        base("EMI calculator", true);
        TextInputEditText principal=input("Loan amount");
        TextInputEditText rate=input("Annual interest rate (%)");
        TextInputEditText years=input("Loan tenure (years)");
        calculateButton("Calculate EMI", () -> safe(() -> {
            double p=val(principal), annual=val(rate), y=val(years);
            if(p<=0 || y<=0 || annual<0) throw new IllegalArgumentException("Enter a positive loan amount and tenure, and a non-negative rate.");
            double n=y*12, r=annual/1200;
            double emi = r==0 ? p/n : p*r*Math.pow(1+r,n)/(Math.pow(1+r,n)-1);
            double total=emi*n;
            result("Monthly EMI", "₹"+fmt(emi), "Total payment ₹"+fmt(total)+"  •  Interest ₹"+fmt(total-p));
        }));
    }

    private void showGst() {
        base("GST calculator", true);
        TextInputEditText amount=input("Amount (₹)");
        TextInputEditText rate=input("GST rate (%)");
        Spinner mode=new Spinner(this);
        String[] choices={"Add GST to amount","Remove GST from inclusive amount"};
        mode.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, choices));
        LinearLayout.LayoutParams mp=new LinearLayout.LayoutParams(-1, dp(52)); mp.topMargin=dp(12); content.addView(mode,mp);
        calculateButton("Calculate GST", () -> safe(() -> {
            double a=val(amount), r=val(rate);
            if(a<0 || r<0) throw new IllegalArgumentException("Values cannot be negative.");
            boolean add=mode.getSelectedItemPosition()==0;
            double baseAmount=add?a:a/(1+r/100);
            double tax=add?a*r/100:a-baseAmount;
            result(add?"Total including GST":"Amount before GST", "₹"+fmt(add?a+tax:baseAmount),
                    "Base ₹"+fmt(baseAmount)+"  •  GST ₹"+fmt(tax));
        }));
    }

    private void showDiscount() {
        base("Discount calculator", true);
        TextInputEditText price=input("Original price (₹)");
        TextInputEditText discount=input("Discount (%)");
        calculateButton("Calculate savings", () -> safe(() -> {
            double p=val(price), d=val(discount);
            if(p<0 || d<0 || d>100) throw new IllegalArgumentException("Discount must be between 0 and 100%.");
            double saved=p*d/100;
            result("Final price", "₹"+fmt(p-saved), "You save ₹"+fmt(saved));
        }));
    }

    private void showInterest(boolean compound) {
        base(compound?"Compound interest":"Simple interest", true);
        TextInputEditText p=input("Principal amount (₹)");
        TextInputEditText r=input("Annual interest rate (%)");
        TextInputEditText t=input("Time (years)");
        Spinner frequency=null;
        if(compound) {
            frequency=new Spinner(this);
            frequency.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                    new String[]{"Annually","Half-yearly","Quarterly","Monthly"}));
            LinearLayout.LayoutParams fp=new LinearLayout.LayoutParams(-1,dp(52)); fp.topMargin=dp(10); content.addView(frequency,fp);
        }
        final Spinner freq=frequency;
        calculateButton("Calculate", () -> safe(() -> {
            double principal=val(p), rate=val(r), years=val(t);
            if(principal<0 || rate<0 || years<0) throw new IllegalArgumentException("Values cannot be negative.");
            double total, interest;
            if(!compound) { interest=principal*rate*years/100; total=principal+interest; }
            else {
                int n=new int[]{1,2,4,12}[freq.getSelectedItemPosition()];
                total=principal*Math.pow(1+rate/(100*n), n*years);
                interest=total-principal;
            }
            result("Total amount", "₹"+fmt(total), "Interest earned ₹"+fmt(interest));
        }));
    }

    private void showAge() {
        base("Age calculator", true);
        TextInputEditText dob=input("Date of birth (YYYY-MM-DD)");
        dob.setInputType(android.text.InputType.TYPE_CLASS_TEXT);
        TextView help=label("Example: 1995-08-21", 12, false, muted());
        content.addView(help);
        calculateButton("Calculate age", () -> safe(() -> {
            String s=dob.getText()==null?"":dob.getText().toString().trim();
            LocalDate birth=LocalDate.parse(s);
            LocalDate today=LocalDate.now();
            if(birth.isAfter(today)) throw new IllegalArgumentException("Birth date cannot be in the future.");
            Period age=Period.between(birth,today);
            result("Your age", age.getYears()+" years", age.getMonths()+" months and "+age.getDays()+" days");
        }));
    }

    private void showConverter() {
        base("Unit converter", true);
        Spinner category=new Spinner(this);
        String[] cats={"Length","Weight","Temperature"};
        category.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,cats));
        content.addView(category,new LinearLayout.LayoutParams(-1,dp(52)));
        TextInputEditText amount=input("Value");
        Spinner from=new Spinner(this), to=new Spinner(this);
        String[][] units={{"Meters","Kilometers","Centimeters","Miles","Feet"},{"Kilograms","Grams","Pounds","Ounces"},{"Celsius","Fahrenheit","Kelvin"}};
        LinearLayout.LayoutParams up=new LinearLayout.LayoutParams(-1,dp(52)); up.topMargin=dp(8);
        content.addView(from,up); content.addView(to,up);
        Runnable update=()->{
            String[] u=units[category.getSelectedItemPosition()];
            from.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,u));
            to.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,u));
            if(u.length>1) to.setSelection(1);
        };
        category.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener(){
            public void onNothingSelected(android.widget.AdapterView<?> p){}
            public void onItemSelected(android.widget.AdapterView<?> p,View v,int pos,long id){update.run();}
        });
        update.run();
        calculateButton("Convert",()->safe(()->{
            double x=val(amount); int cat=category.getSelectedItemPosition();
            String f=(String)from.getSelectedItem(), t=(String)to.getSelectedItem();
            double y;
            if(cat==0) {
                double[] factors={1,1000,.01,1609.344,.3048};
                y=x*factors[index(units[0],f)]/factors[index(units[0],t)];
            } else if(cat==1) {
                double[] factors={1,.001,.45359237,.028349523125};
                y=x*factors[index(units[1],f)]/factors[index(units[1],t)];
            } else {
                double c=f.equals("Celsius")?x:f.equals("Fahrenheit")?(x-32)*5/9:x-273.15;
                y=t.equals("Celsius")?c:t.equals("Fahrenheit")?c*9/5+32:c+273.15;
            }
            result("Converted value",fmt(y)+" "+t,fmt(x)+" "+f+" = "+fmt(y)+" "+t);
        }));
    }

    private int index(String[] a,String s) { for(int i=0;i<a.length;i++) if(a[i].equals(s)) return i; return 0; }

    @Override public void onBackPressed() {
        if (!currentTool.equals("Home")) showHome();
        else super.onBackPressed();
    }
}
