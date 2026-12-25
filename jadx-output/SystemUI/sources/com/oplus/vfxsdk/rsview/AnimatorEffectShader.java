package com.oplus.vfxsdk.rsview;

import android.graphics.RuntimeShader;
import android.util.Log;
import android.view.animation.PathInterpolator;
import com.oplus.posteffect.agsl.ShaderStringCache$cache$1;
import com.oplus.vfxsdk.common.AnimatorType;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.ChannelData;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.RendPass;
import com.oplus.vfxsdk.common.Utils;
import com.oplus.vfxsdk.common.parameter.Param;
import com.oplus.vfxsdk.common.parameter.ParameterFloat;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AnimatorEffectShader extends RuntimeShaderAnimator {
    public static final Companion Companion = new Companion();
    public static final String TAG = "AnimatorEffectShader";
    private AnimatorEffectShader animator;
    private RuntimeShader mEffectShader;
    private final Lazy uniformsMap$delegate;
    private HashMap<String, ChannelData> uniformsMapSync;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AnimatorEffectShader(COEData cOEData, int i, RuntimeShaderOptions runtimeShaderOptions) {
        super(cOEData, i, runtimeShaderOptions);
        this.uniformsMapSync = new HashMap<>();
        this.animator = this;
        this.uniformsMap$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.vfxsdk.rsview.AnimatorEffectShader$uniformsMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final HashMap<String, ChannelData> invoke() {
                HashMap<String, ChannelData> map = this.this$0.getUniformMaps().get(0);
                map.getClass();
                return map;
            }
        });
        doInit();
    }

    private final HashMap<String, ChannelData> getUniformsMap() {
        return (HashMap) this.uniformsMap$delegate.getValue();
    }

    public final <K, V extends ChannelData> HashMap<K, V> deepCopy(HashMap<K, V> map) {
        ShaderStringCache$cache$1 shaderStringCache$cache$1 = (HashMap<K, V>) new HashMap();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            shaderStringCache$cache$1.put(entry.getKey(), entry.getValue().deepCopy());
        }
        return shaderStringCache$cache$1;
    }

    public final RuntimeShader getShader() {
        return this.mEffectShader;
    }

    @Override // com.oplus.vfxsdk.common.AbsAnimator
    public ChannelData getUniformData(String str) {
        return getUniformsMap().get(str);
    }

    @Override // com.oplus.vfxsdk.rsview.RuntimeShaderAnimator
    public final void initEffectShader() {
        Layer layer;
        RendPass[] render;
        Layer layer2;
        RendPass[] render2;
        Log.i(Utils.TAG, getTAG() + "=>load start");
        COEData coeData = getCoeData();
        coeData.getClass();
        Layer[] layers = coeData.getLayers();
        Integer numValueOf = (layers == null || (layer2 = (Layer) ArraysKt___ArraysKt.getOrNull(layers, 0)) == null || (render2 = layer2.getRender()) == null) ? null : Integer.valueOf(render2.length);
        if (numValueOf != null) {
            numValueOf.intValue();
        }
        COEData coeData2 = getCoeData();
        coeData2.getClass();
        Layer[] layers2 = coeData2.getLayers();
        if (layers2 == null || (layer = (Layer) ArraysKt___ArraysKt.getOrNull(layers2, 0)) == null || (render = layer.getRender()) == null) {
            return;
        }
        for (RendPass rendPass : render) {
            Log.i(Utils.TAG, getTAG() + "=>translate start");
            Log.d(getTAG(), "haitest options:" + getOptions());
            this.mEffectShader = createRuntimeShader(rendPass, getOptions());
        }
    }

    @Override // com.oplus.vfxsdk.common.AbsAnimator, com.oplus.vfxsdk.common.IAnimator
    public void onTriger(String str, boolean z, Function0 function0) {
        super.onTriger(str, z, function0);
        if (getAnimatorType() == AnimatorType.Animator) {
            this.uniformsMapSync = deepCopy(getUniformsMap());
        }
        setAnimatorType(AnimatorType.Slot);
    }

    public final void onTrigerAnimNow(String str, boolean z, long j, final Function0 function0) {
        boolean z2;
        int iOrdinal;
        if (getAnimatorType() != AnimatorType.Slot) {
            return;
        }
        Log.i(Utils.TAG, getTAG() + "=>onTrigerAnimNow: " + str + " isSeekMode " + z);
        boolean z3 = true;
        int i = 6;
        if (z) {
            for (Map.Entry<String, ChannelData> entry : getUniformsMap().entrySet()) {
                if (this.uniformsMapSync.get(entry.getKey()) != null && ((iOrdinal = entry.getValue().getType().ordinal()) == 4 || iOrdinal == 6)) {
                    ChannelData value = entry.getValue();
                    ChannelData channelData = this.uniformsMapSync.get(entry.getValue().getName());
                    channelData.getClass();
                    value.setV((Float) channelData.getV());
                    entry.getValue().setUpdateDirty(true);
                }
            }
            if (function0 != null) {
            }
            setAnimatorType(AnimatorType.Animator);
            return;
        }
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        for (Map.Entry<String, ChannelData> entry2 : getUniformsMap().entrySet()) {
            if (this.uniformsMapSync.get(entry2.getKey()) != null) {
                int iOrdinal2 = entry2.getValue().getType().ordinal();
                if (iOrdinal2 == 4 || iOrdinal2 == i) {
                    z2 = z3;
                    Param param = new Param(entry2.getValue().getName(), (Float) entry2.getValue().getV(), new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f), j);
                    AnimatorEffectShader$onTrigerAnimNow$paramter$1 animatorEffectShader$onTrigerAnimNow$paramter$1 = new AnimatorEffectShader$onTrigerAnimNow$paramter$1();
                    animatorEffectShader$onTrigerAnimNow$paramter$1.this$0 = this;
                    animatorEffectShader$onTrigerAnimNow$paramter$1.$uniform = entry2;
                    VarHandle.storeStoreFence();
                    ParameterFloat parameterFloat = new ParameterFloat(param, animatorEffectShader$onTrigerAnimNow$paramter$1);
                    parameterFloat.setAnimEndListener(new Function0() { // from class: com.oplus.vfxsdk.rsview.AnimatorEffectShader.onTrigerAnimNow.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Function0 function02;
                            Log.i(Utils.TAG, AnimatorEffectShader.this.getTAG() + "=>onTrigerAnimNow: anim end " + ref$IntRef.element + " " + ref$IntRef2.element);
                            Ref$IntRef ref$IntRef3 = ref$IntRef2;
                            int i2 = ref$IntRef3.element + 1;
                            ref$IntRef3.element = i2;
                            if (i2 == ref$IntRef.element && (function02 = function0) != null) {
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    this.uniformsMapSync.get(entry2.getValue().getName()).getClass();
                    parameterFloat.animate(r3.getV()).start$1();
                    ref$IntRef.element++;
                } else {
                    z2 = z3;
                }
                z3 = z2;
                i = 6;
            }
        }
        setAnimatorType(AnimatorType.Animator);
    }

    public void setAnimator(AnimatorEffectShader animatorEffectShader) {
        this.animator = animatorEffectShader;
    }

    public final void update() {
        updateShaderUniform(getShader(), getUniformsMap());
    }

    @Override // com.oplus.vfxsdk.rsview.RuntimeShaderAnimator, com.oplus.vfxsdk.common.AbsAnimator, com.oplus.vfxsdk.common.IAnimator
    public AnimatorEffectShader getAnimator() {
        return this.animator;
    }
}
