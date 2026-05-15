package com.example.kashtakalaapp1

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

// ==========================================
// DATA CLASS
// ==========================================
// update
data class Furniture(
    val name: String,
    val description: String,
    val price: String,
    val image: Int
)
//test
// ==========================================
// MAIN ACTIVITY
// ==========================================

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val main = LinearLayout(this)
        main.orientation = LinearLayout.VERTICAL
        main.gravity = Gravity.CENTER
        main.setPadding(40,40,40,40)

        val logo = ImageView(this)
        logo.setImageResource(R.drawable.logo_2)
        logo.layoutParams =
            LinearLayout.LayoutParams(300,300)

        val title = TextView(this)
        title.text = "KASHTA KALA"
        title.textSize = 32f
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Furniture Design Application"
        subtitle.textSize = 18f
        subtitle.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "Get Started"

        main.addView(logo)
        main.addView(title)
        main.addView(subtitle)
        main.addView(button)

        setContentView(main)

        button.setOnClickListener {

            startActivity(
                Intent(this, LoginActivity::class.java)
            )
        }
    }
}

// ==========================================
// LOGIN ACTIVITY
// ==========================================

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(60,60,60,60)

        val title = TextView(this)
        title.text = "LOGIN"
        title.textSize = 28f
        title.gravity = Gravity.CENTER

        val email = EditText(this)
        email.hint = "Enter Email"

        val password = EditText(this)
        password.hint = "Enter Password"

        val login = Button(this)
        login.text = "Login"

        val signup = Button(this)
        signup.text = "Signup"

        layout.addView(title)
        layout.addView(email)
        layout.addView(password)
        layout.addView(login)
        layout.addView(signup)

        setContentView(layout)

        login.setOnClickListener {

            Toast.makeText(
                this,
                "Login Successful",
                Toast.LENGTH_SHORT
            ).show()

            startActivity(
                Intent(this, HomeActivity::class.java)
            )
        }

        signup.setOnClickListener {

            startActivity(
                Intent(this, SignupActivity::class.java)
            )
        }
    }
}

// ==========================================
// SIGNUP ACTIVITY
// ==========================================

class SignupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(60,60,60,60)

        val title = TextView(this)
        title.text = "CREATE ACCOUNT"
        title.textSize = 28f

        val name = EditText(this)
        name.hint = "Enter Name"

        val email = EditText(this)
        email.hint = "Enter Email"

        val password = EditText(this)
        password.hint = "Enter Password"

        val create = Button(this)
        create.text = "Create Account"

        layout.addView(title)
        layout.addView(name)
        layout.addView(email)
        layout.addView(password)
        layout.addView(create)

        setContentView(layout)

        create.setOnClickListener {

            Toast.makeText(
                this,
                "Account Created",
                Toast.LENGTH_SHORT
            ).show()

            startActivity(
                Intent(this, LoginActivity::class.java)
            )
        }
    }
}

// ==========================================
// HOME ACTIVITY
// ==========================================

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mainLayout = LinearLayout(this)
        mainLayout.orientation = LinearLayout.VERTICAL
        mainLayout.setPadding(20,20,20,20)

        val title = TextView(this)
        title.text = "Furniture Catalog"
        title.textSize = 30f

        val recyclerView = RecyclerView(this)
        recyclerView.layoutManager =
            LinearLayoutManager(this)

        val calculator = Button(this)
        calculator.text = "Material Estimator"

        val portfolio = Button(this)
        portfolio.text = "Portfolio"

        mainLayout.addView(title)

        mainLayout.addView(
            recyclerView,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        mainLayout.addView(calculator)
        mainLayout.addView(portfolio)

        setContentView(mainLayout)

        val list = ArrayList<Furniture>()

        list.add(
            Furniture(
                "Modern Sofa",
                "Luxury Wooden Sofa",
                "₹25,000",
                R.drawable.sofa
            )
        )

        list.add(
            Furniture(
                "King Size Bed",
                "Premium Wooden Bed",
                "₹40,000",
                R.drawable.bed
            )
        )

        list.add(
            Furniture(
                "Wooden Cabinet",
                "Storage Cabinet",
                "₹18,000",
                R.drawable.cabinet
            )
        )

        list.add(
            Furniture(
                "Dining Table",
                "6 Seater Table",
                "₹22,000",
                R.drawable.table
            )
        )

        list.add(
            Furniture(
                "Wooden Chair",
                "Comfortable Chair",
                "₹4,000",
                R.drawable.chair
            )
        )

        recyclerView.adapter =
            FurnitureAdapter(list,this)

        calculator.setOnClickListener {

            startActivity(
                Intent(this, CalculatorActivity::class.java)
            )
        }

        portfolio.setOnClickListener {

            startActivity(
                Intent(this, PortfolioActivity::class.java)
            )
        }
    }
}

// ==========================================
// ADAPTER
// ==========================================

class FurnitureAdapter(
    private val list: List<Furniture>,
    private val context: Context
) : RecyclerView.Adapter<FurnitureAdapter.ViewHolder>() {

    class ViewHolder(card: CardView)
        : RecyclerView.ViewHolder(card) {

        val image =
            (card.getChildAt(0) as LinearLayout)
                .getChildAt(0) as ImageView

        val name =
            (card.getChildAt(0) as LinearLayout)
                .getChildAt(1) as TextView

        val desc =
            (card.getChildAt(0) as LinearLayout)
                .getChildAt(2) as TextView

        val price =
            (card.getChildAt(0) as LinearLayout)
                .getChildAt(3) as TextView
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val card = CardView(context)

        card.radius = 20f
        card.setContentPadding(20,20,20,20)

        val layout = LinearLayout(context)
        layout.orientation = LinearLayout.VERTICAL

        val image = ImageView(context)
        image.layoutParams =
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                500
            )

        val name = TextView(context)
        name.textSize = 24f

        val desc = TextView(context)
        desc.textSize = 18f

        val price = TextView(context)
        price.textSize = 20f

        layout.addView(image)
        layout.addView(name)
        layout.addView(desc)
        layout.addView(price)

        card.addView(layout)

        return ViewHolder(card)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val furniture = list[position]

        holder.image.setImageResource(furniture.image)
        holder.name.text = furniture.name
        holder.desc.text = furniture.description
        holder.price.text = furniture.price

        holder.itemView.setOnClickListener {

            val intent =
                Intent(
                    context,
                    FurnitureDetailActivity::class.java
                )

            intent.putExtra("name", furniture.name)
            intent.putExtra("desc", furniture.description)
            intent.putExtra("price", furniture.price)
            intent.putExtra("image", furniture.image)

            context.startActivity(intent)
        }
    }
}

// ==========================================
// DETAIL ACTIVITY
// ==========================================

class FurnitureDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30,30,30,30)

        val image = ImageView(this)
        image.setImageResource(
            intent.getIntExtra("image",0)
        )

        val name = TextView(this)
        name.text = intent.getStringExtra("name")
        name.textSize = 30f

        val desc = TextView(this)
        desc.text = intent.getStringExtra("desc")
        desc.textSize = 22f

        val price = TextView(this)
        price.text = intent.getStringExtra("price")
        price.textSize = 26f

        layout.addView(image)
        layout.addView(name)
        layout.addView(desc)
        layout.addView(price)

        setContentView(layout)
    }
}

// ==========================================
// CALCULATOR
// ==========================================

class CalculatorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40,40,40,40)

        val title = TextView(this)
        title.text = "Material Estimator"
        title.textSize = 28f

        val length = EditText(this)
        length.hint = "Enter Length"

        val width = EditText(this)
        width.hint = "Enter Width"

        val button = Button(this)
        button.text = "Calculate"

        val result = TextView(this)
        result.textSize = 24f

        layout.addView(title)
        layout.addView(length)
        layout.addView(width)
        layout.addView(button)
        layout.addView(result)

        setContentView(layout)

        button.setOnClickListener {

            val l =
                length.text.toString().toDoubleOrNull() ?: 0.0

            val w =
                width.text.toString().toDoubleOrNull() ?: 0.0

            val cost = l * w * 100

            result.text =
                "Estimated Cost : ₹$cost"
        }
    }
}

// ==========================================
// PORTFOLIO
// ==========================================

class PortfolioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = TextView(this)

        text.text =
            "Completed Furniture Works\n\n" +
                    "1. Wooden Sofa\n" +
                    "2. Dining Table\n" +
                    "3. Kitchen Cabinet\n" +
                    "4. King Size Bed\n" +
                    "5. Wooden Chair"

        text.textSize = 24f
        text.setPadding(40,40,40,40)

        setContentView(text)
    }
}