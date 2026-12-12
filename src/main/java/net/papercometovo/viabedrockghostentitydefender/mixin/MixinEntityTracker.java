package net.papercometovo.viabedrockghostentitydefender.mixin;

import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import com.viaversion.viaversion.libs.fastutil.longs.Long2ObjectMap;
import net.raphimc.viabedrock.api.model.entity.Entity;
import net.raphimc.viabedrock.protocol.storage.EntityTracker;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EntityTracker.class)
public class MixinEntityTracker {
	@Shadow
	@Final
    private Int2ObjectMap<Long> javaIdToUniqueId;

	@Shadow
	@Final
	private Long2ObjectMap<Entity> entities;

	/**
	 * @author PaperCometOvO
	 * @reason to fix NPE
	 */
	@Overwrite
    public Entity getEntityByJid(int javaId) {
		final Long uniqueId = this.javaIdToUniqueId.get(javaId);
		if (uniqueId == null) {
			return null;
		}
		return this.entities.get((long) this.javaIdToUniqueId.get(javaId));
	}
}