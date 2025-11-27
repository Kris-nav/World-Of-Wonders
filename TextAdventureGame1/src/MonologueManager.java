public class MonologueManager {

    public static void simulateLoadingScreen() {
        String topBottom = "==============================================================================================================================================================================================\n" +
                "==============================================================================================================================================================================================\n";
        String middle = "" +
                "                 *          *          *     *              *          *       *        *          *                  *          *                   *     *    *          *\n" +
                "                 *          *     ******     *         ******           *       *       *     ******         ****  ****           *         ****  ****     *    *     ******\n" +
                "                 *          *     *          *         *           ***  *        *   *  *     *                    *         ***  *               *        *    *     *\n" +
                "                 *    *     *         *      *         *          *     *     *     *   *         *                *        *     *               *             *         *\n" +
                "                 *     *    *     *****      *         *          *     *     *    *    *     *****                *        *     *               *        ***  *     *****\n" +
                "                    *   *   *     *          *         *                *     *         *     *                    *              *               *        *    *     *\n" +
                "                   *        *          *         *   *      *   *       *     *         *          *               *      *       *               *        *    *          *                           \n" +
                "               ****      ****   ********   *******    *******    *******    ***       ***   ********             ***       *******              ***      ***  ***   ********\n" +
                "\n" +
                "\n" +
                "    *          *          *           *      *              *                    *           *           *          *          *      *     *          *           *          *           *  \n" +
                "    *          *           *     ****  *     *               *                    *     ******           *          *           *      *    *           *     ******     ****  *      *****\n" +
                "    *          *      ***  *     *     *     *         ****  *               ***  *     *                *          *      ***  *       *   *     ****  *     *          *     *      *\n" +
                "    *    *     *     *     *           *     *         *     *              *     *         *            *    *     *     *     *           *     *     *         *            *   *\n" +
                "    *     *    *     *     *     *  ***      *         *     *              *     *     *****            *     *    *     *     *     *     *     *     *     *****      *  ***     ****  \n" +
                "       *   *   *           *     *   *       *         *     *                    *     *                   *   *   *           *     *     *     *     *     *          *   *            *\n" +
                "      *        *   *       *     *    *          *           *            *       *     *                  *        *   *       *     *     *           *          *     *    *           *\n" +
                "  ****      ****    *******    ***   ***   *******   ********              *******    ***              ****      ****    *******    ***   ***   ********    ********   ***   ***   *******\n";
        long characterDelay = 10;
        long boxDelay = 400;

        for (int i = 0; i < 1; i++) {
            System.out.println();
            TextAdventureGame.printSlowly(topBottom, characterDelay);
            TextAdventureGame.printSlowly(middle, characterDelay);
            TextAdventureGame.printSlowly(topBottom, characterDelay);
            System.out.println();
            try {
                Thread.sleep(boxDelay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // ADDED: Missing helper method required by TextAdventureGame.java for printing text chunks.
    public static long randomDelayGenerator(long max){
        return (long) (Math.random() * max) + 1;
    }

    public static void runGameIntroMonologue() {
        printGameOpening();
        printFunFact();
        printStoryPart1();
        printStoryPart2();
        printStoryPart3();
        printStoryPart4();
        printStoryPart5();
        printStoryPart6();
        printStoryPart7();
        printStoryPart8();
    }

    public static void printGameOpening() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("You are a college student returning to your home province during a break.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("After months of city life, the quiet roads, trees, and mountain air bring a", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("sense of peace—but also memories.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("As the bus drives deeper into the province, stories from your childhood", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("start flooding back—tales your grandparents once told you.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("Stories about mythical creatures—some dark, some from", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("folklore. Some terrifying, some friendly… if you're kind to them.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("Three hours into the ride, almost home, you suddenly remember a particular", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("creature your grandfather told you about.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("“What was it called again…? Ah, yes... a Sigbin.”", TextAdventureGame.TEXT_DELAY);
        System.out.println();
    }

    public static void printFunFact() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("Fun Fact: The Sigbin is a legendary", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("creature in Philippine folklore. It’s said to come out at night and suck blood", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("from the shadows of its victims. It walks backwards, with its head", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("between its legs, and can become invisible to humans.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("Some tales say powerful sorcerers or albularyos keep them as familiars or pets.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static void printStoryPart1() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("When you arrived home, the first thing you noticed was your grandfather", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("placing rotten meat mixed with pig's blood outside the house.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("You thought nothing of it—maybe just something he did to get rid of waste.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("But the next morning, the meat was gone.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("You went outside to investigate. Everything", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("looked normal—just an empty bowl... and a rock", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("beside it.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static void printStoryPart2() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("Suddenly, your grandpa shouted:", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("“BE CAREFUL!”", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("You laughed. “What? It's just a—”", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("The rock moved. And then it changed.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("It shifted and twisted, revealing a", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("horrifying creature walking backward, head tucked between its legs—a", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("real Sigbin.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("Terrified, you froze.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static void printStoryPart3() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("Your grandfather calmly approached and told you what it was. Then, he shared", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("a secret—", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("He was an Albularyo: a folk healer with deep knowledge of", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("ancient rituals, herbal medicine, and mythical beings.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("That explained everything.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("He began teaching you his secrets. Over the next three months,", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("your knowledge of these creatures—and how to handle them—grew.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static void printStoryPart4() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("One", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("night, you and your grandfather were deep in the dark woods, searching for", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("unknown creatures", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static void printStoryPart5() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("You heard a sound.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("“Just the wind,” your grandpa said.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("But something in your gut told you—this wasn't the wind.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("And then… you saw it.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("A towering creature with the head of a horse and the body", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("of a man—a Tikbalang.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("Your grandfather, once known as one of the strongest albularyos in", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("the region, stepped forward.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("But this was your first time seeing a Tikbalang. You froze.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("The creature lunged—grabbed your grandfather—and disappeared into", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("the trees.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static void printStoryPart6() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("Your journey begins.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("Your grandfather has been taken.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("To save him, you must capture and befriend mythical creatures,", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("gaining their power to face those who seek to control the darkness.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("Along the way, you meet a strange old man.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("He claims to have known your grandfather. He tells you:", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static void printStoryPart7() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("“If you want to save him, you must find the 4 ancient amulets—the", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("legendary Anting-Anting. Only then will you be strong enough", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("to defeat the Tikbalang.”", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("He continues:", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("“Tikbalangs can be commanded", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("by those who hold their spirit. Someone must have sent it to take your grandfather.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static void printStoryPart8() {
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("To obtain the Anting-Anting, you must defeat 3 powerful albularyos,", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("each guarding one in a different town. The final one is hidden in a place only", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("revealed to those who prove worthy.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("But you won’t make it alone.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("You must train, explore, and capture", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("creatures across the land. These beings—both strange and powerful—will", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("help you grow strong enough to face what lies ahead.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static boolean printTown2Monologue() {
        System.out.println();
        System.out.println("********************");
        System.out.println("* WELCOM TO TOWN 2 *");
        System.out.println("********************");
        System.out.println();

        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();

        TextAdventureGame.printSlowlyWithDelay("Woah, I still can’t believe I defeated the first albularyo and captured different creatures! But honestly,", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("I almost lost that fight—I need to get stronger if I’m going to save my grandpa.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("I think I’m ready to move on to the next town.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("I remember my friend Danielle’s house is there. I hope I get to see him again.", TextAdventureGame.TEXT_DELAY);
        System.out.println();

        System.out.println("Do you want to enter Town 2? (y/n)");

        String confirmation = TextAdventureGame.waitForInput().toLowerCase();

        System.out.println("------------------------------------------");

        return confirmation.equals("y") || confirmation.equals("yes");
    }

    public static void printTown3Monologue() {
        System.out.println();
        System.out.println("*****************************");
        System.out.println("* WELCOME TO MANOLO FORTICH *");
        System.out.println("*****************************");
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();

        TextAdventureGame.printSlowlyWithDelay("Finally... just one more Anting-Anting to go. Then, I can finally save Grandpa.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("But from what I’ve heard… there are no more towns nearby. I don’t know where else to look.", TextAdventureGame.TEXT_DELAY);
        System.out.println();

        TextAdventureGame.printSlowlyWithDelay("Hello, child. You’ve grown stronger since we last met.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("I’m here to help you. From what I know…", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("There’s only one place left where your grandpa could be.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("It’s called Manolo Fortich.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("If you go there, I’m sure you’ll find him.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("Thank you. I’ll prepare for the journey right away.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("Manolo Fortich…", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("Hang in there, Grandpa. I’m coming to save you.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        TextAdventureGame.printSlowlyWithDelay("After hours of traveling…", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("I’ve finally reached the town of Manolo Fortich.", TextAdventureGame.TEXT_DELAY);
        System.out.println();
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
        System.out.println("------------------------------------------");
    }

    public static void printFinalAlbularyoMonologue() {
        TextAdventureGame.printSlowlyWithDelay("\nAHH yes, " + GameStatus.playerName + "…", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("You may have defeated my creatures…", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("But you have not seen it all.", TextAdventureGame.TEXT_DELAY);
        System.out.println("(A deep rumble shakes the ground. The silhouette of a man steps forward. His cloak falls, revealing a familiar face.)");
        TextAdventureGame.waitForInput();
        TextAdventureGame.printSlowlyWithDelay("\n" + GameStatus.playerName + ":", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("gasp!", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("S–Sir Khai?!", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.waitForInput();
        TextAdventureGame.printSlowlyWithDelay("\nSir Khai:", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("YESSS, " + GameStatus.playerName + "… It was me.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("You FAILED my sacred exam.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("So I had no choice… but to punish you.", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.waitForInput();
        TextAdventureGame.printSlowlyWithDelay("\n" + GameStatus.playerName + ":", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("You… you’re the one who captured my grandpa!", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.waitForInput();
        TextAdventureGame.printSlowlyWithDelay("\nSir Khai:", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.printSlowlyWithDelay("And now… I’ll show you TRUE judgment.", TextAdventureGame.TEXT_DELAY);
        System.out.println("(Lightning cracks. The ground splits open as a massive figure emerges behind Sir Khai: the Tikbalang. Sir Khai raises his arms and begins to merge with the beast.)");
        TextAdventureGame.waitForInput();
        TextAdventureGame.printSlowlyWithDelay("THEY MERGE… REVEALING THE FINAL FORM: KHAIBALANG", TextAdventureGame.TEXT_DELAY);
        TextAdventureGame.waitForInput();
    }

    public static void printPostKhaibalangMonologue() {
        TextAdventureGame.printSlowlyWithDelay("\nThe battlefield is silent. The dust settles. Sir Khai’s monstrous form, Khaibalang, collapses to one knee.\n", 70);
        TextAdventureGame.printSlowlyWithDelay(GameStatus.playerName.toUpperCase() + ":\n\"SIR KHAI... or should I say... KHAIBALANG...\"", 70);
        TextAdventureGame.printSlowlyWithDelay("\"I'm sorry for failing your exam... but kidnapping my grandpa? That’s not the way to teach a lesson.\"\n", 70);
        TextAdventureGame.printSlowlyWithDelay("KHAIBALANG (weakly):\n\"I... I’m sorry. But the Tikbalang... it told me this was the only way... The only way to make you stronger.\"\n", 70);
        TextAdventureGame.printSlowlyWithDelay(GameStatus.playerName.toUpperCase() + ":\n\"Enough lies. Where is my Grandpa?! How do I get him back?!\"\n", 70);
        TextAdventureGame.printSlowlyWithDelay("KHAIBALANG:\n\"I’ll tell you... I’ll tell you everyth—AHHH! MY BODY... WHAT’S HAPPENING TO ME?!\"\n", 70);
        TextAdventureGame.printSlowlyWithDelay("Suddenly, the Tikbalang’s voice booms from the shadows.", 70);
        TextAdventureGame.printSlowlyWithDelay("TIKBALANG:\n\"You FAILED me, Khai. You were weak. Now… I’ll kill you myself!\"\n", 70);
        TextAdventureGame.printSlowlyWithDelay("Thunder cracks. Shadows twist. But in the chaos... you hear a familiar voice...\n", 70);
        TextAdventureGame.printSlowlyWithDelay("GRANDPA (whispering):\n\"The... anting-anting... Put them... on his neck...\"\n", 70);
        TextAdventureGame.printSlowlyWithDelay("[ "+ GameStatus.playerName +"  uses all 3 Anting-Anting]", 70);
        TextAdventureGame.printSlowlyWithDelay("You rush forward, dodging the shadowy attacks, and latch the three glowing Anting-Anting around the Tikbalang’s neck. A blinding flash erupts—\n", 70);
        TextAdventureGame.printSlowlyWithDelay("The Tikbalang lets out a scream... then vanishes into smoke.\n", 70);
        TextAdventureGame.printSlowlyWithDelay("The cursed bracelet shatters. Your Grandpa collapses to the ground... free at last.\n", 70);
        TextAdventureGame.printSlowlyWithDelay("[Cutscene: Reunion with Grandpa]\n", 70);
        TextAdventureGame.printSlowlyWithDelay("GRANDPA (smiling, teary):\n\"You did it... " + GameStatus.playerName + "... You really did it.\"\n", 70);
        TextAdventureGame.printSlowlyWithDelay("\"Thank you, my grandson. You’ve grown strong... Stronger than I ever was.\"", 70);
        TextAdventureGame.printSlowlyWithDelay("You help him to his feet. Sir Khai lies unconscious nearby, his breathing slow but steady.\n", 70);
        TextAdventureGame.printSlowlyWithDelay("[3 HOURS LATER...]\n", 70);
        TextAdventureGame.printSlowlyWithDelay("Sir Khai slowly opens his eyes. The sun is setting. He looks up at you with shame.", 70);
        TextAdventureGame.printSlowlyWithDelay("SIR KHAI:\n\"... " + GameStatus.playerName + "... I’m sorry. For everything I did.\"", 70);
        TextAdventureGame.printSlowlyWithDelay("\"I know what I did isn’t easy to forgive. I lost my way.\"", 70);
        TextAdventureGame.printSlowlyWithDelay(GameStatus.playerName.toUpperCase() + ":\n\"It’s okay, Sir Khai. I’m sorry too. Next time, I’ll study harder... and I’ll pass that exam. I promise.\"", 70);
        TextAdventureGame.printSlowlyWithDelay("SIR KHAI (smiling faintly):\n\"Then how about this... Come with me. Back to the city. There’s still more I can teach you—properly, this time.\"", 70);
    }
}