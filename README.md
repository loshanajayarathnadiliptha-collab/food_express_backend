# food_express_backend

# 🍔 FoodExpress - Frontend Web Application

FoodExpress is a modern, high-performance food ordering dashboard built with React.js. It features a seamless user experience with real-time cart updates, category filtering, and smooth UI animations.

## 🚀 Key Features & Functionality
- **Dynamic Dashboard:** Fetches real-time food data from a Spring Boot backend.
- **Advanced Filtering:** Users can filter meals by category (Pizza, Burger, etc.) and search by name.
- **Modern Cart UI:** A sticky sidebar basket that calculates sub-totals and allows easy item removal.
- **Cinematic Experience:** High-quality video background for Login/Signup and glassmorphism-inspired UI components.
- **Responsive Animations:** Integrated "Animate-On-Scroll" (AOS) style effects and hover transitions for a premium feel.

---

## 🛠️ Technical Stack
- **Library:** React.js (Hooks: `useState`, `useEffect`)
- **Styling:** Bootstrap 5, Custom CSS3, Glassmorphism
- **API Communication:** Axios (for fetching data from Spring Boot)
- **Notifications:** SweetAlert2 (for interactive success/error alerts)
- **Icons:** Bootstrap Icons

---

## ⚠️ Challenges Faced & Technical Solutions (Bug Log)

During the development phase, I encountered several technical challenges. Here is how I resolved them:

### 1. Grid Layout & Component Syncing
- **Challenge:** The Dashboard layout was initially breaking when the sticky cart was added, and the items were overlapping.
- **Solution:** I utilized Bootstrap's Grid system (`col-md-8` and `col-md-4`) and applied `sticky-top` with a custom `z-index`. This ensured the cart remains visible while scrolling through the food items.

### 2. State Management for Cart Count
- **Challenge:** Updating the cart badge in the Navbar when an item was added from the Dashboard component.
- **Solution:** Implemented **Lifting State Up**. I managed the `cart` state in the main `Dashboard.js` and passed it as a prop to the `Navbar` component, enabling real-time badge updates.

### 3. Syntax & Parsing Errors (Unexpected Token)
- **Challenge:** Encountered a `Parsing error: Unexpected token` during the final UI cleanup, which halted the build process.
- **Solution:** Debugged the JSX structure to identify mismatched `<div>` tags and misplaced `export` statements. Cleaned up the return block to ensure a single parent wrapper (`dashboard-wrapper`).

### 4. Git Branching Conflicts (Main vs Master)
- **Challenge:** After pushing the code, the files were not visible in the `main` branch due to a default `master` branch push.
- **Solution:** Performed a **Pull Request & Merge** on GitHub to consolidate the `master` branch code into the `main` branch, ensuring all project files are visible on the repository homepage.

### 5. Visibility of Form Labels
- **Challenge:** On the Signup page, labels were invisible due to the white text blending with a light background overlay.
- **Solution:** Refined the CSS by applying `text-dark` and `fw-bold` classes to ensure high readability and better accessibility.

---

## ⚙️ Setup Instructions
1. Clone the repository.
2. Ensure you have Node.js installed.
3. Run `npm install` to download dependencies.
4. Run `npm start` to view the application at `localhost:3000`.

---
**Developed with ❤️ for Academic Purposes.**
