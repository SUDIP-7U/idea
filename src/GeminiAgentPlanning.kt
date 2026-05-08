fun main() {

    val shoppingList = mutableListOf<String>()

    while (true) {

        println("\n===== SHOPPING LIST MENU =====")
        println("1. Add Item")
        println("2. View List")
        println("3. Exit")
        print("Enter your choice: ")

        val choice = readlnOrNull()?.toIntOrNull()

        when (choice) {

            1 -> {
                print("Enter item name: ")
                val item = readlnOrNull()

                if (!item.isNullOrEmpty()) {
                    shoppingList.add(item)
                    println("✅ $item added to the list")
                } else {
                    println("❌ Invalid! Item name cannot be empty")
                }
            }

            2 -> {
                if (shoppingList.isNotEmpty()) {
                    println("\n📋 Your Shopping List:")
                    for (item in shoppingList) {
                        println("   - $item")
                    }
                } else {
                    println("🛒 Shopping list is empty!")
                }
            }

            3 -> {
                println("👋 Goodbye! Happy shopping!")
                break   // লুপ থেকে বের হয়ে প্রোগ্রাম শেষ
                // shoja banglaii loop theke ber hoye gelow

            }

            else -> {

                println("❌ Invalid choice! Please enter 1, 2 or 3")

            }
        }
    }
}