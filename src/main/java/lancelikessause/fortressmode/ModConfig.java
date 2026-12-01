package lancelikessause.fortressmode;

public class ModConfig {
	/**Mob knockbacks**/
	public static float monsterknockback = 0.2f;
	public static float zombieKnockback = 0.1f;
	/**Mob speeds**/
	public static float skeletonMoveSpeed = 1.2f;
	public static float creeperMoveSpeed = 1.2f;
	public static float zombieMoveSpeed = 0.9f;
	public static float spiderMoveSpeed = 1.4f;
	/**Creeper stats**/
	public static double creeperJumpHeight = 0.42D;
	public static double creeperJumpStage = 4f;
	/**Mob detection ranges**/
	public static float monsterSightRange = 30f;
	public static float zombieSmellRange = 40f;
	/**Mob Health**/
	public static int slimeMaxHealth = 10;
	public static int zombieMaxHealth = 40;
	public static int armoredZombieMaxHealth = 80;
	/**Others**/
	public static long spiderWebLife = 30L;
	public static float skeletonRetreatDistance =  5f;
	public static float skeletonRetreatSpeed = 0.06f;
	public static int skeletonFireRate = 25;
	public static float skeletonProjectileSpeed = 0.8f;
	public static int spiderFireRate = 30;
	public static float spiderProjectileSpeed = 1.5f;
	public static float spiderFireDistance = 15f;
	public static int wolfAngryChance = 50;
	public static int zombiePigAngryChance = 10;
	public static int slimeJumpDelay = 4;
	public static int pigRamWait = 200;
	public static int rawMeatPosionChance = 3;
	public static int bedBreakChance = 3;


	public static void initialize() {
	}
}
