package com.oplus.vfxsdk.common;

import com.oplus.vfxsdk.common.parameter.IPop;
import com.oplus.vfxsdk.common.parameter.IUpdate;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AnimatorNative extends AbsAnimator {
    public static final Companion Companion = new Companion();
    public static final String TAG = "VFX:AnimatorNative";
    private AnimatorNative animator;
    private HashMap<String, ChannelData> builtinAnimMap;
    private final IPop pop;
    private IUpdate update;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.vfxsdk.common.AnimatorNative$initBuiltin$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements IUpdate {
        public /* synthetic */ AnimLine $animeLine;
        public /* synthetic */ ChannelData $channelData;

        @Override // com.oplus.vfxsdk.common.parameter.IUpdate
        public void updateValue(String str, Object obj) {
            this.$channelData.addChannel(obj, this.$animeLine.getIndex());
        }

        @Override // com.oplus.vfxsdk.common.parameter.IUpdate
        public void updateValueIndex(ChannelData channelData, String str, Object obj, int i) {
            IUpdate.DefaultImpls.updateValueIndex(this, channelData, str, obj, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.vfxsdk.common.AnimatorNative$initBuiltin$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements IPop {
        @Override // com.oplus.vfxsdk.common.parameter.IPop
        public Object popValue(ChannelData channelData, String str, int i) {
            Object channel;
            return (channelData == null || (channel = channelData.getChannel(i)) == null) ? new Object() : channel;
        }
    }

    public AnimatorNative(COEData cOEData, int i) {
        super(cOEData, i);
        this.animator = this;
        this.builtinAnimMap = new HashMap<>();
        this.update = new AnimatorNative$update$1();
        this.pop = new AnimatorNative$pop$1();
    }

    public final HashMap<String, ChannelData> getBuiltinAnimMap() {
        return this.builtinAnimMap;
    }

    public final IPop getPop() {
        return this.pop;
    }

    public final IUpdate getUpdate() {
        return this.update;
    }

    @Override // com.oplus.vfxsdk.common.AbsAnimator
    public HashMap<String, Animator> initAnimators(IUpdate iUpdate, IPop iPop) {
        return super.initAnimators(this.update, this.pop);
    }

    public final void initBuiltin(Animator animator, AnimLine animLine, IUpdate iUpdate) {
        String str = COEParse.Companion.getBuiltinAnimLineMap().get(animLine.getKey());
        if (str == null) {
            return;
        }
        ChannelData channelData = this.builtinAnimMap.containsKey(str) ? this.builtinAnimMap.get(str) : new ChannelData();
        channelData.getClass();
        channelData.setName(str);
        channelData.setType(animLine.getType());
        IKey iKey = (IKey) ArraysKt___ArraysKt.getOrNull(animLine.getAnimKeys(), 0);
        channelData.addChannel(Float.valueOf(iKey != null ? iKey.getValue() : 0.0f), animLine.getIndex());
        animLine.setChannelData(channelData);
        int iHashCode = animLine.hashCode();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$channelData = channelData;
        anonymousClass1.$animeLine = animLine;
        VarHandle.storeStoreFence();
        animator.setAnimLineUpdate(iHashCode, anonymousClass1);
        animator.setAnimLinePop(animLine.hashCode(), new AnonymousClass2());
        this.builtinAnimMap.put(channelData.getName(), channelData);
        channelData.setUpdate(iUpdate);
    }

    public final void initBuiltinAnimMap(HashMap<String, AnimatorValue> map, IUpdate iUpdate) {
        Animator animator;
        for (Map.Entry<String, AnimatorValue> entry : map.entrySet()) {
            HashMap<String, Animator> animators = getAnimators();
            if (animators == null || (animator = animators.get(entry.getKey())) == null) {
                return;
            }
            for (AnimLine animLine : entry.getValue().getAnimLines()) {
                initBuiltin(animator, animLine, iUpdate);
            }
        }
    }

    public void setAnimator(AnimatorNative animatorNative) {
        this.animator = animatorNative;
    }

    public final void setUpdate(IUpdate iUpdate) {
        this.update = iUpdate;
    }

    @Override // com.oplus.vfxsdk.common.AbsAnimator, com.oplus.vfxsdk.common.IAnimator
    public AnimatorNative getAnimator() {
        return this.animator;
    }
}
