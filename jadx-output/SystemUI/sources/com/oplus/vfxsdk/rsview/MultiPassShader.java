package com.oplus.vfxsdk.rsview;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.vfxsdk.common.AnimatorType;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.ChannelData;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.RendPass;
import com.oplus.vfxsdk.common.UniformType;
import com.oplus.vfxsdk.common.Utils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MultiPassShader extends RuntimeShaderAnimator {
    public static final Companion Companion = new Companion();
    public static final String TAG = "MultiPassAnimator";
    private MultiPassShader animator;
    private HashMap<Integer, RuntimeShader> runtimeShaderMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MultiPassShader(COEData cOEData, RuntimeShaderOptions runtimeShaderOptions) {
        super(cOEData, 0, runtimeShaderOptions);
        this.animator = this;
        this.runtimeShaderMap = new HashMap<>();
        doInit();
    }

    public final RenderEffect getRenderEffect(int i, int i2) {
        ChannelData channelData;
        Collection<ChannelData> collectionValues;
        Object next;
        ArrayList arrayList = new ArrayList();
        HashMap<Integer, HashMap<String, ChannelData>> uniformMaps = getUniformMaps();
        if (this.runtimeShaderMap.size() > 1 && this.runtimeShaderMap.size() == uniformMaps.size()) {
            for (Map.Entry<Integer, RuntimeShader> entry : this.runtimeShaderMap.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                RuntimeShader value = entry.getValue();
                if (iIntValue > 0) {
                    HashMap<String, ChannelData> map = uniformMaps.get(Integer.valueOf(iIntValue));
                    if (map == null || (collectionValues = map.values()) == null) {
                        channelData = null;
                    } else {
                        Iterator<T> it = collectionValues.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (UniformType.UseFBO == ((ChannelData) next).getType()) {
                                break;
                            }
                        }
                        channelData = (ChannelData) next;
                    }
                    if (channelData != null && channelData.getName() != null) {
                        value.setFloatUniform(Bundler$$ExternalSyntheticOutline0.m(channelData.getName(), "_size"), i, i2);
                        arrayList.add(RenderEffect.createRuntimeShaderEffect(value, channelData.getName()));
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        RenderEffect renderEffectCreateChainEffect = (RenderEffect) arrayList.get(0);
        for (int i3 = 1; i3 < arrayList.size(); i3++) {
            renderEffectCreateChainEffect = RenderEffect.createChainEffect((RenderEffect) arrayList.get(i3), renderEffectCreateChainEffect);
            Log.d(getTAG(), "createChainEffect");
        }
        return renderEffectCreateChainEffect;
    }

    public final RuntimeShader getShader(int i) {
        return this.runtimeShaderMap.get(Integer.valueOf(i));
    }

    public final List<RuntimeShader> getShaders() {
        return CollectionsKt___CollectionsKt.toList(this.runtimeShaderMap.values());
    }

    @Override // com.oplus.vfxsdk.rsview.RuntimeShaderAnimator
    public final void initEffectShader() {
        RendPass[] render;
        Log.i(Utils.TAG, getTAG() + "=>load start");
        COEData coeData = getCoeData();
        coeData.getClass();
        Layer[] layers = coeData.getLayers();
        if (layers != null) {
            int i = 0;
            Layer layer = (Layer) ArraysKt___ArraysKt.getOrNull(layers, 0);
            if (layer == null || (render = layer.getRender()) == null) {
                return;
            }
            int length = render.length;
            int i2 = 0;
            while (i < length) {
                RendPass rendPass = render[i];
                int i3 = i2 + 1;
                Log.i(Utils.TAG, getTAG() + "=>translate start");
                try {
                    this.runtimeShaderMap.put(Integer.valueOf(i2), createRuntimeShader(rendPass, getOptions()));
                } catch (Exception e) {
                    Log.e(Utils.TAG, getTAG() + "=>translate error", e);
                }
                i++;
                i2 = i3;
            }
        }
    }

    @Override // com.oplus.vfxsdk.common.AbsAnimator, com.oplus.vfxsdk.common.IAnimator
    public void onTriger(String str, boolean z, Function0 function0) {
        super.onTriger(str, z, function0);
        setAnimatorType(AnimatorType.Slot);
    }

    public void setAnimator(MultiPassShader multiPassShader) {
        this.animator = multiPassShader;
    }

    public final boolean supportMultiPass() {
        return this.runtimeShaderMap.size() > 1;
    }

    public final void update() {
        for (Map.Entry<Integer, HashMap<String, ChannelData>> entry : getUniformMaps().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            updateShaderUniform(this.runtimeShaderMap.get(Integer.valueOf(iIntValue)), entry.getValue());
        }
    }

    @Override // com.oplus.vfxsdk.rsview.RuntimeShaderAnimator, com.oplus.vfxsdk.common.AbsAnimator, com.oplus.vfxsdk.common.IAnimator
    public MultiPassShader getAnimator() {
        return this.animator;
    }
}
