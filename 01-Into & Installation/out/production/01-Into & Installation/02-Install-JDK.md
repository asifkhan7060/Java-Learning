# Complete JDK 27 Installation & Setup Guide (Windows)

## Step 1: Check Your System Architecture
1. Open Windows **Settings** > **System** > **About**.
2. Confirm your **System type** is **64-bit operating system, x64-based processor**.

## Step 2: Download & Install JDK 27
1. Go to the [Oracle Java Downloads](https://oracle.com) page.
2. Select the **JDK 27** tab, then click the **Windows** tab.
3. Click the download link next to **x64 Installer** (`.exe`).
4. Double-click the downloaded `.exe` file and click **Next** through the installation wizard until it finishes installing to `C:\Program Files\Java\jdk-27.0.1.1`.
5. Click **Close**.

## Step 3: Copy the JDK Folder Path
1. Open **File Explorer** and go to `C:\Program Files\Java\jdk-27.0.1.1`.
2. Click the address bar at the top and copy the full path (`C:\Program Files\Java\jdk-27.0.1.1`).

## Step 4: Set `JAVA_HOME` Environment Variable
1. Press the Windows key, type **Environment Variables**, and open **Edit the system environment variables**.
2. Click **Environment Variables...** at the bottom.
3. Under **System variables**, click **New...** (or select **`JAVA_HOME`** and click **Edit...** if it already exists).
4. Enter:
    * **Variable name:** `JAVA_HOME`
    * **Variable value:** `C:\Program Files\Java\jdk-27.0.1.1`
5. Click **OK**.

## Step 5: Add `%JAVA_HOME%\bin` to System `Path`
1. Under **System variables**, find **`Path`**, select it, and click **Edit...**.
2. Click **New** and type:
   ```text
   %JAVA_HOME%\bin
   ```
3. Click **OK** on all three open windows (**Edit environment variable**, **Environment Variables**, and **System Properties**) to save.

## Step 6: Verify Installation in Command Prompt
1. Open **Command Prompt** (`cmd`).
2. Run:
   ```cmd
   java --version
   ```
3. Confirm the output displays `java 27.0.1.1`.
