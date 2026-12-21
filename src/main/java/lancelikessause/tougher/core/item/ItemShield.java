/*** Attacking with the shield dones extra knockback and damages the shield**//*

	@Override
	public boolean hitEntity(@NotNull ItemStack selfStack, @NotNull Mob target, @NotNull Mob attacker) {
		target.fling(target.xd * this.knockback, target.yd * 0, target.zd * this.knockback, 0.5F);
		selfStack.damageItem(1, attacker);

		return true;
	}

	public int getDamageVsEntity(@NotNull ItemStack selfStack, @NotNull Entity entity) {
		return this.weaponDamage;
	}

	public int getProtection() {return this.protection;}

	public float getKnockbackReduction() { return this.knockbackReduction; }
}
*/
