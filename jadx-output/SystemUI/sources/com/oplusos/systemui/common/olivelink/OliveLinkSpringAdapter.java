package com.oplusos.systemui.common.olivelink;

import com.innopeaktech.olivelink.server_1_18.OliveLink;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OliveLinkSpringAdapter implements Spring {
    private final OliveLink.Spring spring;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OliveLink.SpringType.values().length];
            try {
                iArr[OliveLink.SpringType.SPRING_INTERPOLATOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OliveLink.SpringType.SPRING_ANIMATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OliveLinkSpringAdapter(OliveLink.Spring spring) {
        this.spring = spring;
    }

    @Override // com.oplusos.systemui.common.olivelink.Spring
    public final float bounce() {
        return this.spring.bounce();
    }

    @Override // com.oplusos.systemui.common.olivelink.Spring
    public final float dampingRatio() {
        return this.spring.dampingRatio();
    }

    @Override // com.oplusos.systemui.common.olivelink.Spring
    public final float response() {
        return this.spring.response();
    }

    @Override // com.oplusos.systemui.common.olivelink.Spring
    public SpringType springType() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.spring.springType().ordinal()];
        if (i == 1) {
            return SpringType.SPRING_INTERPOLATOR;
        }
        if (i == 2) {
            return SpringType.SPRING_ANIMATION;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // com.oplusos.systemui.common.olivelink.Spring
    public final float stiffness() {
        return this.spring.stiffness();
    }

    @Override // com.oplusos.systemui.common.olivelink.Spring
    public final float velocity() {
        return this.spring.velocity();
    }
}
