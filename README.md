# Java Person Project - Spring 2026

This is a Java project configured to run and debug in GitHub Codespaces.

## Quick Start with Codespaces

### Opening the Project in Codespaces

1. **From the GitHub Repository:**
   - Navigate to https://github.com/tccmobile/PersonMSpr2026B
   - Click the green **"Code"** button
   - Select the **"Codespaces"** tab
   - Click **"Create codespace on main"**

2. **Wait for Setup:**
   - GitHub will automatically build the Codespace with Java 21 pre-installed
   - The environment includes all necessary extensions for Java development
   - This typically takes 2-3 minutes

### Running Java Code

Once the Codespace is open:

1. **Open the Terminal:**
   - Press `` Ctrl+` `` (backtick) to open the integrated terminal

2. **Compile Java Files:**
   ```bash
   javac src/Main.java
   ```

3. **Run Java Programs:**
   ```bash
   java -cp src Main
   ```

### Debugging Java Code

The Codespace includes the Extension Pack for Java with debugging capabilities:

1. **Set Breakpoints:**
   - Click on the line number in your Java file to set a breakpoint

2. **Start Debugging:**
   - Press `F5` or go to **Run > Start Debugging**
   - Select **"Java"** as the debug environment
   - The debugger will pause at your breakpoints

3. **Debug Controls:**
   - **Step Over** (F10): Execute current line
   - **Step Into** (F11): Enter function calls
   - **Step Out** (Shift+F11): Exit current function
   - **Continue** (F5): Resume execution
   - **View Variables:** Check the "Variables" panel on the left sidebar

### Project Structure

```
PersonMSpr2026B/
├── .devcontainer/          # Codespace configuration
│   └── devcontainer.json   # Development environment setup
├── src/                    # Java source files
├── .gitignore             # Git ignore rules
└── README.md              # This file
```

### Codespace Environment Details

- **Java Version:** 21
- **IDE:** Visual Studio Code
- **Extensions Installed:**
  - Extension Pack for Java
  - Test Runner for Java
  - Maven for Java
  - GitHub CLI

### Tips & Tricks

- **Maven Support:** If you have a `pom.xml`, Maven is available:
  ```bash
  mvn clean compile
  mvn test
  mvn package
  ```

- **Port Forwarding:** Ports 8080 and 8443 are pre-configured for forwarding (useful for web applications)

- **GitHub CLI:** The `gh` command is available in the terminal for GitHub operations

### Stopping & Resuming Codespaces

- **Stop:** Click the Codespaces menu in VS Code and select "Stop Current Codespace" (preserves your environment)
- **Resume:** Return to your repository and click "Code" > "Codespaces" > select your Codespace to resume
- **Delete:** Unused Codespaces are automatically deleted after 30 days of inactivity

### Troubleshooting

**Java not found?**
- The Codespace environment may still be initializing. Wait a moment and reload the terminal.

**Debug not working?**
- Ensure you've opened a `.java` file before pressing F5
- Check that you have a valid Java file with a `main` method

**Terminal issues?**
- Try opening a new terminal: Terminal > New Terminal

### Need Help?

- [GitHub Codespaces Documentation](https://docs.github.com/en/codespaces)
- [VS Code Java Extension Guide](https://code.visualstudio.com/docs/languages/java)
- [Java Debugging in VS Code](https://code.visualstudio.com/docs/java/java-debugging)