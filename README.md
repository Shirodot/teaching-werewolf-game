#  狼人殺文字版遊戲 (Teaching Werewolf Game)

## 學生資訊
* **課程名稱：** [Java 程式設計(一)]
* **學號：** [1113405032]


---

## 📝 專案簡介 (Project Overview)
這是一個基於 Java 主控台 (Console) 開發的文字版狼人殺遊戲。
本專案為課程作業，分為兩個階段（Assignment 1 & 2），旨在透過實作完整的遊戲邏輯，循序漸進地練習 Java 的基礎語法與物件導向程式設計 (OOP) 核心概念。

---

## 🎯 作業完成項目 (Assignments)

### 🟢 階段一：基礎功能 (Assignment 1)
實作了最基本的狼人殺遊戲流程：
- **基本角色分配：** 支援狼人 (Werewolf) 與村民 (Villager)。
- **遊戲迴圈：** 包含夜晚階段（狼人殺人）與白天階段（討論與投票）。
- **勝負判定：** 檢查狼人是否全滅，或狼人數量是否壓制村民。
- **學習重點：** 熟練運用 `for` / `while` 迴圈、`if` 條件判斷、一維陣列 (Arrays) 以及使用 `Scanner` 讀取使用者輸入。

### 🚀 階段二：進階物件導向 (Assignment 2)
在基礎版本的架構上進行升級，導入更完善的物件導向設計：
- **多種角色與技能 (Multiple Roles & Abilities)：** - 新增 **預言家 (Seer)**：夜晚可查驗玩家所屬陣營。
  - 新增 **小丑 (Jester)**：無夜晚技能，但若在白天被投票出局即可單獨獲勝。
- **陣營系統 (Camps)：** 將玩家明確劃分為好人 (Good)、壞人 (Bad) 與中立 (Neutral) 陣營。
- **封裝特性 (Encapsulation)：** 將 `Player` 類別的屬性設為 `private`，並嚴格透過公開方法 (Getter/Setter) 進行資料存取，保護程式安全性。
- **自訂遊戲設定：** 支援彈性設定遊戲總人數與角色數量。

---

## 💻 如何執行 (How to Run)

1. 確保您的電腦已安裝 [Java JDK](https://www.oracle.com/java/technologies/downloads/)，或直接使用 **GitHub Codespaces** 開啟本專案。
2. 開啟終端機 (Terminal / Command Prompt) 並切換至專案資料夾。
3. 輸入以下指令編譯 Java 檔案：
   ```bash
   javac TeachingWerewolfGame.java
4. java TeachingWerewolfGame.java
5. java TeachingWerewolfGame