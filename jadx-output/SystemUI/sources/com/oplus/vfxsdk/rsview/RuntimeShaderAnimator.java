package com.oplus.vfxsdk.rsview;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.PorterDuff;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.util.Base64;
import android.util.Log;
import android.view.animation.PathInterpolator;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.effectengine.blur.BlurConstantsKt;
import com.oplus.vfxsdk.common.AbsAnimator;
import com.oplus.vfxsdk.common.COEAGSLTranslater;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.ChannelData;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.RendPass;
import com.oplus.vfxsdk.common.Uniform;
import com.oplus.vfxsdk.common.UniformType;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RuntimeShaderAnimator extends AbsAnimator {
    private final String TAG;
    private final RuntimeShaderOptions options;
    private HashMap<String, PorterDuff.Mode> portDuffModeMap;

    public RuntimeShaderAnimator(COEData cOEData, int i, RuntimeShaderOptions runtimeShaderOptions) {
        super(cOEData, i);
        this.options = runtimeShaderOptions;
        this.TAG = getClass().getSimpleName();
        this.portDuffModeMap = new HashMap<>();
    }

    public final RuntimeShader createRuntimeShader(RendPass rendPass, RuntimeShaderOptions runtimeShaderOptions) {
        Bitmap bitmapDecodeByteArray;
        List listEmptyList;
        Log.i(getTAG(), getTAG() + "=>translate start");
        RuntimeShader runtimeShader = new RuntimeShader(COEAGSLTranslater.Companion.translateGLSLToAGSLSimple(rendPass.getFs(), (!runtimeShaderOptions.getEnableBlend() || getPorterDuffMode(0) == PorterDuff.Mode.SRC_OVER) ? runtimeShaderOptions.getAlphaPreMultiplied() : false, runtimeShaderOptions.getTextureUVFlip()));
        Log.i(getTAG(), getTAG() + "=>translate end");
        Iterator<T> it = rendPass.getUniforms().keySet().iterator();
        while (it.hasNext()) {
            Uniform uniform = rendPass.getUniforms().get((String) it.next());
            if (uniform != null) {
                Log.i(getTAG(), "Uniform name:" + uniform.getName() + ", type:" + uniform.getType() + ", value:" + uniform.getValue() + ", x:" + uniform.getX() + ", y:" + uniform.getY());
                if (!Intrinsics.areEqual(uniform.getName(), BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION)) {
                    if (uniform.getType() == UniformType.Texture) {
                        if (uniform.getValue() != null) {
                            Integer wrapMode = uniform.getWrapMode();
                            Shader.TileMode tileMode = (wrapMode != null && wrapMode.intValue() == 10497) ? Shader.TileMode.REPEAT : (wrapMode != null && wrapMode.intValue() == 33648) ? Shader.TileMode.MIRROR : (wrapMode != null && wrapMode.intValue() == 33071) ? Shader.TileMode.CLAMP : (wrapMode != null && wrapMode.intValue() == 33069) ? Shader.TileMode.DECAL : Shader.TileMode.REPEAT;
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            if (runtimeShaderOptions.getUseHardwareBitmap()) {
                                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                                Log.d(getTAG(), "create HardwareBitmap");
                            }
                            if (uniform.getValue() instanceof String) {
                                List<String> listSplit = new Regex(",").split((String) uniform.getValue(), 0);
                                if (listSplit.isEmpty()) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    byte[] bArrDecode = Base64.decode(((String[]) listEmptyList.toArray(new String[0]))[1], 0);
                                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                } else {
                                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                                    while (listIterator.hasPrevious()) {
                                        if (listIterator.previous().length() != 0) {
                                            listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                            break;
                                        }
                                    }
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    byte[] bArrDecode2 = Base64.decode(((String[]) listEmptyList.toArray(new String[0]))[1], 0);
                                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode2, 0, bArrDecode2.length, options);
                                }
                            } else if (uniform.getValue() instanceof ByteBuffer) {
                                ByteBuffer byteBuffer = (ByteBuffer) uniform.getValue();
                                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity(), options);
                            } else {
                                bitmapDecodeByteArray = null;
                            }
                            if (bitmapDecodeByteArray != null) {
                                if (runtimeShaderOptions.getEnableFlipBitmap() && uniform.getFlip()) {
                                    bitmapDecodeByteArray = BitmapUtil.Companion.flipVertical(bitmapDecodeByteArray, true);
                                }
                                BitmapShader bitmapShader = new BitmapShader(bitmapDecodeByteArray, tileMode, tileMode);
                                bitmapShader.setFilterMode(2);
                                runtimeShader.setInputShader(uniform.getName(), bitmapShader);
                                runtimeShader.setFloatUniform(Bundler$$ExternalSyntheticOutline0.m(uniform.getName(), "_size"), bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                            }
                        }
                    } else if (uniform.getType() == UniformType.Color || uniform.getType() == UniformType.Vec4) {
                        runtimeShader.setFloatUniform(uniform.getName(), uniform.getX(), uniform.getY(), uniform.getZ(), uniform.getW());
                    } else if (uniform.getType() == UniformType.Vec3) {
                        runtimeShader.setFloatUniform(uniform.getName(), uniform.getX(), uniform.getY(), uniform.getZ());
                    } else if (uniform.getType() == UniformType.Vec2) {
                        runtimeShader.setFloatUniform(uniform.getName(), uniform.getX(), uniform.getY());
                    } else if (uniform.getType() == UniformType.Range) {
                        if (uniform.getValue() instanceof Float) {
                            runtimeShader.setFloatUniform(uniform.getName(), ((Float) uniform.getValue()).floatValue());
                        }
                    } else if (uniform.getType() == UniformType.Float) {
                        runtimeShader.setFloatUniform(uniform.getName(), ((Float) uniform.getValue()).floatValue());
                    } else if (uniform.getType() == UniformType.Int) {
                        runtimeShader.setIntUniform(uniform.getName(), ((Integer) uniform.getValue()).intValue());
                    }
                }
            }
        }
        runtimeShader.setFloatUniform("u_matResolution", new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        Log.i(getTAG(), getTAG() + "=>setUniform end");
        return runtimeShader;
    }

    public final void doInit() {
        this.portDuffModeMap.put("770+771", PorterDuff.Mode.SRC_OVER);
        this.portDuffModeMap.put("1+1", PorterDuff.Mode.ADD);
        this.portDuffModeMap.put("1+769", PorterDuff.Mode.SCREEN);
        this.portDuffModeMap.put("774+0", PorterDuff.Mode.MULTIPLY);
        initUniformMap();
        for (Map.Entry<Integer, HashMap<String, ChannelData>> entry : getUniformMaps().entrySet()) {
            entry.getKey().intValue();
            for (Map.Entry<String, ChannelData> entry2 : entry.getValue().entrySet()) {
                entry2.getKey();
                ChannelData value = entry2.getValue();
                RuntimeShaderAnimator$doInit$1$1$1 runtimeShaderAnimator$doInit$1$1$1 = new RuntimeShaderAnimator$doInit$1$1$1();
                runtimeShaderAnimator$doInit$1$1$1.$uniformData = value;
                runtimeShaderAnimator$doInit$1$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                value.setUpdate(runtimeShaderAnimator$doInit$1$1$1);
            }
        }
        initEffectShader();
        Log.d(getTAG(), "initUniformMap passSize:" + getUniformMaps().size());
        RuntimeShaderAnimator$doInit$cb$1 runtimeShaderAnimator$doInit$cb$1 = new RuntimeShaderAnimator$doInit$cb$1();
        runtimeShaderAnimator$doInit$cb$1.this$0 = this;
        VarHandle.storeStoreFence();
        initStateParams(runtimeShaderAnimator$doInit$cb$1, new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f), 400L);
        RuntimeShaderAnimator$doInit$update$1 runtimeShaderAnimator$doInit$update$1 = new RuntimeShaderAnimator$doInit$update$1();
        runtimeShaderAnimator$doInit$update$1.this$0 = this;
        VarHandle.storeStoreFence();
        initAnimators(runtimeShaderAnimator$doInit$update$1, new RuntimeShaderAnimator$doInit$pop$1());
    }

    @Override // com.oplus.vfxsdk.common.AbsAnimator, com.oplus.vfxsdk.common.IAnimator
    public abstract /* synthetic */ AbsAnimator getAnimator();

    public final RuntimeShaderOptions getOptions() {
        return this.options;
    }

    public final PorterDuff.Mode getPorterDuffMode(int i) {
        Layer layer = (Layer) ArraysKt___ArraysKt.getOrNull(getCoeData().getLayers(), i);
        Integer numValueOf = layer != null ? Integer.valueOf(layer.getBlendSfactor()) : null;
        Layer layer2 = (Layer) ArraysKt___ArraysKt.getOrNull(getCoeData().getLayers(), i);
        Integer numValueOf2 = layer2 != null ? Integer.valueOf(layer2.getBlendDfactor()) : null;
        Log.d(getTAG(), "getPorterDuffMode srcFactor:" + numValueOf + ", dstFactor:" + numValueOf2);
        if (numValueOf == null || numValueOf2 == null) {
            return PorterDuff.Mode.SRC_OVER;
        }
        String str = numValueOf + "+" + numValueOf2;
        PorterDuff.Mode orDefault = this.portDuffModeMap.getOrDefault(str, PorterDuff.Mode.SRC_OVER);
        Log.d(getTAG(), "getPorterDuffMode, key: " + str + " mode:" + orDefault.name());
        return orDefault;
    }

    public String getTAG() {
        return this.TAG;
    }

    public abstract void initEffectShader();

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void setParameter(String str, T... tArr) {
        ChannelData uniformData;
        if (str == null || (uniformData = getUniformData(str)) == null) {
            return;
        }
        uniformData.setUpdateDirty(true);
        int length = tArr.length;
        if (length != 0) {
            int i = 0;
            if (length == 1) {
                uniformData.setV(tArr[0]);
                return;
            }
            Object[] objArr = tArr[0];
            if (objArr instanceof Integer) {
                int[] iArr = new int[tArr.length];
                int length2 = tArr.length;
                while (i < length2) {
                    iArr[i] = ((Integer) tArr[i]).intValue();
                    i++;
                }
                uniformData.setV(iArr);
                return;
            }
            if (objArr instanceof Float) {
                float[] fArr = new float[tArr.length];
                int length3 = tArr.length;
                while (i < length3) {
                    fArr[i] = ((Float) tArr[i]).floatValue();
                    i++;
                }
                uniformData.setV(fArr);
            }
        }
    }

    public final void updateAnimValue(String str, Object obj, int i) {
        ChannelData uniformData = getUniformData(str);
        if (uniformData == null) {
            return;
        }
        uniformData.setUpdateDirty(true);
        Object v = uniformData.getV();
        if (v != null) {
            if (v instanceof float[]) {
                ((float[]) v)[i] = ((Float) obj).floatValue();
            } else {
                uniformData.setV(obj);
            }
        }
    }

    public final void updateShaderUniform(RuntimeShader runtimeShader, HashMap<String, ChannelData> map) {
        for (Map.Entry<String, ChannelData> entry : map.entrySet()) {
            if (entry.getValue().getUpdateDirty()) {
                int iOrdinal = entry.getValue().getType().ordinal();
                if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                    if (runtimeShader != null) {
                        runtimeShader.setFloatUniform(entry.getValue().getName(), (float[]) entry.getValue().getV());
                    }
                } else if (iOrdinal != 4) {
                    if ((iOrdinal == 5 || iOrdinal == 6) && runtimeShader != null) {
                        runtimeShader.setFloatUniform(entry.getValue().getName(), ((Float) entry.getValue().getV()).floatValue());
                    }
                } else if (runtimeShader != null) {
                    runtimeShader.setIntUniform(entry.getValue().getName(), ((Integer) entry.getValue().getV()).intValue());
                }
                entry.getValue().setUpdateDirty(false);
            }
        }
    }
}
