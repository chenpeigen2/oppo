package com.oplus.vfxsdk.common;

import android.animation.TimeInterpolator;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.animation.PathInterpolator;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.api.ILinkProxy;
import com.oplus.vfxsdk.common.parameter.AbsParameter;
import com.oplus.vfxsdk.common.parameter.ICallback;
import com.oplus.vfxsdk.common.parameter.IParameter;
import com.oplus.vfxsdk.common.parameter.IPop;
import com.oplus.vfxsdk.common.parameter.IUpdate;
import com.oplus.vfxsdk.common.parameter.Param;
import com.oplus.vfxsdk.common.parameter.ParameterFloat;
import com.oplus.vfxsdk.common.parameter.ParameterFloatArray;
import com.oplus.vfxsdk.common.parameter.ParameterInt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.SequencesKt___SequencesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AbsAnimator implements IAnimator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "VFX:AbsAnimator";
    private Function0 animatorEndCb;
    private Function0 animatorStartCb;
    private final COEData coeData;
    private ILinkProxy iLinkProxy;
    public final int layerIndex;
    public int parameterCount;
    public int stateAnimatorStartedCount;
    private ArrayList<StateAnimParam> stateAnims;
    private AnimatorType animatorType = AnimatorType.Animator;
    private HashMap<String, Animator> animatorMap = new HashMap<>();
    private HashMap<Integer, HashMap<String, ChannelData>> uniformMapList = new HashMap<>();
    private ArrayList<Map<String, IParameter>> defaultPassParam = new ArrayList<>();
    private final AnimatorHandler animatorHandler = new AnimatorHandler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getTAG() {
            return AbsAnimator.TAG;
        }

        public final void setAnimLinePop(AnimLine animLine, IParameter iParameter) {
            AbsAnimator$Companion$setAnimLinePop$1 absAnimator$Companion$setAnimLinePop$1 = new AbsAnimator$Companion$setAnimLinePop$1();
            absAnimator$Companion$setAnimLinePop$1.$parameter = iParameter;
            VarHandle.storeStoreFence();
            animLine.setPop(absAnimator$Companion$setAnimLinePop$1);
        }

        public final void setAnimLineUpdate(AnimLine animLine, IParameter iParameter) {
            AbsAnimator$Companion$setAnimLineUpdate$1 absAnimator$Companion$setAnimLineUpdate$1 = new AbsAnimator$Companion$setAnimLineUpdate$1();
            absAnimator$Companion$setAnimLineUpdate$1.$parameter = iParameter;
            VarHandle.storeStoreFence();
            animLine.setUpdate(absAnimator$Companion$setAnimLineUpdate$1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class StateAnimParam {
        private final AbsParameter defaultParameter;
        private final Object deltaValue;
        public boolean isDone;
        private final Object srcValue;
        private final UniformValue uniformValue;

        public StateAnimParam(AbsParameter absParameter, UniformValue uniformValue, Object obj, Object obj2, boolean z) {
            this.defaultParameter = absParameter;
            this.uniformValue = uniformValue;
            this.srcValue = obj;
            this.deltaValue = obj2;
            this.isDone = z;
        }

        public final AbsParameter component1() {
            return this.defaultParameter;
        }

        public final UniformValue component2() {
            return this.uniformValue;
        }

        public final Object component3() {
            return this.srcValue;
        }

        public final Object component4() {
            return this.deltaValue;
        }

        public final StateAnimParam copy(AbsParameter absParameter, UniformValue uniformValue, Object obj, Object obj2, boolean z) {
            return new StateAnimParam(absParameter, uniformValue, obj, obj2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StateAnimParam)) {
                return false;
            }
            StateAnimParam stateAnimParam = (StateAnimParam) obj;
            return Intrinsics.areEqual(this.defaultParameter, stateAnimParam.defaultParameter) && Intrinsics.areEqual(this.uniformValue, stateAnimParam.uniformValue) && Intrinsics.areEqual(this.srcValue, stateAnimParam.srcValue) && Intrinsics.areEqual(this.deltaValue, stateAnimParam.deltaValue) && this.isDone == stateAnimParam.isDone;
        }

        public final AbsParameter getDefaultParameter() {
            return this.defaultParameter;
        }

        public final Object getDeltaValue() {
            return this.deltaValue;
        }

        public final Object getSrcValue() {
            return this.srcValue;
        }

        public final UniformValue getUniformValue() {
            return this.uniformValue;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int hashCode() {
            int iHashCode = (this.uniformValue.hashCode() + (this.defaultParameter.hashCode() * 31)) * 31;
            Object obj = this.srcValue;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.deltaValue;
            int iHashCode3 = (iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
            boolean z = this.isDone;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return iHashCode3 + i;
        }

        public final void setDone(boolean z) {
            this.isDone = z;
        }

        public String toString() {
            AbsParameter absParameter = this.defaultParameter;
            UniformValue uniformValue = this.uniformValue;
            Object obj = this.srcValue;
            Object obj2 = this.deltaValue;
            boolean z = this.isDone;
            StringBuilder sb = new StringBuilder("StateAnimParam(defaultParameter=");
            sb.append(absParameter);
            sb.append(", uniformValue=");
            sb.append(uniformValue);
            sb.append(", srcValue=");
            sb.append(obj);
            sb.append(", deltaValue=");
            sb.append(obj2);
            sb.append(", isDone=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.vfxsdk.common.AbsAnimator$onTriger$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements FrameListener {
        public /* synthetic */ ArrayList $animParameters;
        public /* synthetic */ Function0 $endCb;
        public /* synthetic */ AbsAnimator this$0;
    }

    public AbsAnimator(COEData cOEData, int i) {
        this.coeData = cOEData;
        this.layerIndex = i;
    }

    public static void parseUniform(Uniform uniform, int i, HashMap map) {
        ChannelData channelData = new ChannelData();
        channelData.setName(uniform.getName());
        channelData.setType(uniform.getType());
        channelData.setPassId(i);
        if (!Intrinsics.areEqual(uniform.getName(), "iResolution")) {
            switch (uniform.getType().ordinal()) {
                case 0:
                    channelData.setV(new float[]{uniform.getX(), uniform.getY()});
                    break;
                case 1:
                    channelData.setV(new float[]{uniform.getX(), uniform.getY(), uniform.getZ()});
                    break;
                case 2:
                case 3:
                    channelData.setV(new float[]{uniform.getX(), uniform.getY(), uniform.getZ(), uniform.getW()});
                    break;
                case 4:
                    channelData.setV((Integer) uniform.getValue());
                    break;
                case 5:
                    channelData.setV((Float) uniform.getValue());
                    break;
                case 6:
                    channelData.setV((Float) uniform.getValue());
                    break;
                case 7:
                case 8:
                case 9:
                    break;
                default:
                    MotionLayout$$ExternalSyntheticOutline0.m("Unsupported uniform type: ", uniform.getType().name(), TAG);
                    break;
            }
        }
        map.put(uniform.getName(), channelData);
    }

    public static void setParamValue(AbsParameter absParameter, Object[] objArr) {
        float fFloatValue;
        if (absParameter instanceof ParameterFloat) {
            ((ParameterFloat) absParameter).updateValue((Float) objArr[0]);
            return;
        }
        if (absParameter instanceof ParameterInt) {
            ((ParameterInt) absParameter).updateValue((Integer) objArr[0]);
            return;
        }
        if (absParameter instanceof ParameterFloatArray) {
            ParameterFloatArray parameterFloatArray = (ParameterFloatArray) absParameter;
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                if (obj instanceof Integer) {
                    fFloatValue = ((Number) obj).intValue();
                } else {
                    if (!(obj instanceof Float)) {
                        Path$$ExternalSyntheticBUOutline0.m("cannot convert");
                        return;
                    }
                    fFloatValue = ((Number) obj).floatValue();
                }
                arrayList.add(Float.valueOf(fFloatValue));
            }
            parameterFloatArray.updateValue(CollectionsKt___CollectionsKt.toFloatArray(arrayList));
        }
    }

    public final void bindAnimLine(AnimLine animLine, IUpdate iUpdate, IPop iPop) {
        String name = animLine.getName();
        Iterator<Map<String, IParameter>> it = this.defaultPassParam.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Iterator<Map.Entry<String, IParameter>> it2 = it.next().entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry<String, IParameter> next = it2.next();
                String key = next.getKey();
                IParameter value = next.getValue();
                if (Intrinsics.areEqual(key, name)) {
                    Companion companion = Companion;
                    companion.setAnimLineUpdate(animLine, value);
                    companion.setAnimLinePop(animLine, value);
                    z = true;
                    break;
                }
            }
            if (z) {
                break;
            }
        }
        ChannelData uniformData = getUniformData(animLine.getName());
        if (uniformData != null) {
            animLine.setChannelData(uniformData);
        }
        animLine.setUpdate(iUpdate);
        animLine.setPop(iPop);
    }

    public final boolean equalValue(IParameter iParameter, UniformValue uniformValue) {
        Object[] values = uniformValue.getValues();
        if (iParameter instanceof ParameterFloat) {
            if (values.length != 0) {
                Object obj = values[0];
                if ((obj instanceof Number) && ((Number) ((ParameterFloat) iParameter).getValue()).floatValue() == ((Number) obj).floatValue()) {
                    return true;
                }
            }
        } else if (iParameter instanceof ParameterInt) {
            if (values.length != 0) {
                Object obj2 = values[0];
                if ((obj2 instanceof Number) && ((Number) ((ParameterInt) iParameter).getValue()).intValue() == ((Number) obj2).intValue()) {
                    return true;
                }
            }
        } else if (iParameter instanceof ParameterFloatArray) {
            ParameterFloatArray parameterFloatArray = (ParameterFloatArray) iParameter;
            if (values.length == ((float[]) parameterFloatArray.getValue()).length) {
                if (values.length == 0 && ((float[]) parameterFloatArray.getValue()).length == 0) {
                    return true;
                }
                try {
                    int length = values.length;
                    for (int i = 0; i < length; i++) {
                        Object obj3 = values[i];
                        if (!(obj3 instanceof Number)) {
                            throw new IllegalArgumentException("Unsupported type: " + Reflection.getOrCreateKotlinClass(obj3.getClass()).getSimpleName());
                        }
                        if (((float[]) ((ParameterFloatArray) iParameter).getValue())[i] == ((Number) obj3).floatValue()) {
                        }
                    }
                    return true;
                } catch (Exception e) {
                    throw new IllegalArgumentException(FileProvider$$ExternalSyntheticOutline0.m("Error converting target values: ", e.getMessage()), e);
                }
            }
        }
        return false;
    }

    public final void findAnimatorByKey(String str, Function1 function1) {
        this.animatorType = AnimatorType.Animator;
        HashMap<String, Animator> animators = getAnimators();
        if (animators == null || !animators.containsKey(str)) {
            return;
        }
        Animator animator = animators.get(str);
        animator.getClass();
        function1.invoke(animator);
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public HashMap<String, PassParams[]> getAllTrigers() {
        Layer layer;
        Layer[] layers = this.coeData.getLayers();
        if (layers == null || (layer = (Layer) ArraysKt___ArraysKt.getOrNull(layers, this.layerIndex)) == null) {
            return null;
        }
        return layer.getParams();
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public abstract /* synthetic */ AbsAnimator getAnimator();

    public final AnimatorHandler getAnimatorHandler() {
        return this.animatorHandler;
    }

    public final HashMap<String, Animator> getAnimatorMap() {
        return this.animatorMap;
    }

    public final AnimatorType getAnimatorType() {
        return this.animatorType;
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public HashMap<String, Animator> getAnimators() {
        return this.animatorMap;
    }

    public final COEData getCoeData() {
        return this.coeData;
    }

    public final ArrayList<Map<String, IParameter>> getDefaultPassParam() {
        return this.defaultPassParam;
    }

    public final int getLayerIndex() {
        return this.layerIndex;
    }

    public final int getParameterCount() {
        return this.parameterCount;
    }

    public final int getStateAnimatorStartedCount() {
        return this.stateAnimatorStartedCount;
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public PassParams[] getTriger(String str) {
        Layer layer;
        HashMap<String, PassParams[]> params;
        Layer[] layers = this.coeData.getLayers();
        if (layers == null || (layer = (Layer) ArraysKt___ArraysKt.getOrNull(layers, this.layerIndex)) == null || (params = layer.getParams()) == null) {
            return null;
        }
        return params.get(str);
    }

    public ChannelData getUniformData(final String str) {
        return (ChannelData) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(this.uniformMapList.entrySet()), new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.getUniformData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final ChannelData invoke(Map.Entry<Integer, HashMap<String, ChannelData>> entry) {
                return entry.getValue().get(str);
            }
        }));
    }

    public final HashMap<Integer, HashMap<String, ChannelData>> getUniformMaps() {
        return this.uniformMapList;
    }

    public final void initAnimator(String str, AnimatorValue animatorValue, IUpdate iUpdate, IPop iPop) {
        for (AnimLine animLine : animatorValue.getAnimLines()) {
            bindAnimLine(animLine, iUpdate, iPop);
        }
        Animator animator = new Animator(animatorValue, this.coeData.getExpressions(), this.iLinkProxy);
        animator.init();
        this.animatorMap.put(str, animator);
    }

    public HashMap<String, Animator> initAnimators(IUpdate iUpdate, IPop iPop) {
        HashMap<String, AnimatorValue> animParams;
        Layer layer = (Layer) ArraysKt___ArraysKt.getOrNull(this.coeData.getLayers(), this.layerIndex);
        if (layer != null && (animParams = layer.getAnimParams()) != null) {
            for (Map.Entry<String, AnimatorValue> entry : animParams.entrySet()) {
                initAnimator(entry.getKey(), entry.getValue(), iUpdate, iPop);
            }
        }
        return this.animatorMap;
    }

    public final ArrayList<Map<String, IParameter>> initStateParams(ICallback iCallback, TimeInterpolator timeInterpolator, long j) {
        HashMap<String, PassParams[]> params;
        PassParams[] passParamsArr;
        int i;
        Iterator<IndexedValue> it;
        float fFloatValue;
        Layer layer = (Layer) ArraysKt___ArraysKt.getOrNull(this.coeData.getLayers(), this.layerIndex);
        if (layer != null && (params = layer.getParams()) != null && (passParamsArr = params.get("default")) != null) {
            Iterator<IndexedValue> it2 = ArraysKt___ArraysKt.withIndex(passParamsArr).iterator();
            while (it2.hasNext()) {
                IndexedValue next = it2.next();
                int i2 = next.index;
                PassParams passParams = (PassParams) next.value;
                AbsAnimator$initStateParams$1$1$update$1 absAnimator$initStateParams$1$1$update$1 = new AbsAnimator$initStateParams$1$1$update$1();
                absAnimator$initStateParams$1$1$update$1.$cb = iCallback;
                absAnimator$initStateParams$1$1$update$1.$index = i2;
                VarHandle.storeStoreFence();
                HashMap map = new HashMap();
                UniformValue[] uniformPrams = passParams.getUniformPrams();
                int length = uniformPrams.length;
                int i3 = 0;
                int i4 = 0;
                while (i4 < length) {
                    UniformValue uniformValue = uniformPrams[i4];
                    int iOrdinal = uniformValue.getType().ordinal();
                    boolean z = true;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        i = i3;
                        float[] bezier = uniformValue.getBezier();
                        String name = uniformValue.getName();
                        Object[] values = uniformValue.getValues();
                        ArrayList arrayList = new ArrayList(values.length);
                        int length2 = values.length;
                        int i5 = i;
                        while (i5 < length2) {
                            boolean z2 = z;
                            Object obj = values[i5];
                            Iterator<IndexedValue> it3 = it2;
                            if (obj instanceof Integer) {
                                fFloatValue = ((Number) obj).intValue();
                            } else {
                                if (!(obj instanceof Float)) {
                                    Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Invalid value type for parameter ", uniformValue.getName()));
                                    return null;
                                }
                                fFloatValue = ((Number) obj).floatValue();
                            }
                            arrayList.add(Float.valueOf(fFloatValue));
                            i5++;
                            z = z2;
                            it2 = it3;
                        }
                        it = it2;
                        map.put(uniformValue.getName(), new ParameterFloatArray(new Param(name, CollectionsKt___CollectionsKt.toFloatArray(arrayList), new PathInterpolator(bezier[i], bezier[z ? 1 : 0], bezier[2], bezier[3]), j), absAnimator$initStateParams$1$1$update$1));
                    } else {
                        if (iOrdinal == 4) {
                            i = i3;
                            map.put(uniformValue.getName(), new ParameterInt(new Param(uniformValue.getName(), (Integer) uniformValue.getValues()[i], timeInterpolator, j), absAnimator$initStateParams$1$1$update$1));
                        } else if (iOrdinal != 6) {
                            it = it2;
                            i = i3;
                        } else {
                            float[] bezier2 = uniformValue.getBezier();
                            i = i3;
                            map.put(uniformValue.getName(), new ParameterFloat(new Param(uniformValue.getName(), (Float) uniformValue.getValues()[i3], new PathInterpolator(bezier2[i], bezier2[1], bezier2[2], bezier2[3]), uniformValue.getDuration()), absAnimator$initStateParams$1$1$update$1));
                        }
                        it = it2;
                    }
                    i4++;
                    it2 = it;
                    i3 = i;
                }
                this.parameterCount = map.size() + this.parameterCount;
                this.defaultPassParam.add(map);
                it2 = it2;
            }
        }
        return this.defaultPassParam;
    }

    public final void initUniformMap() {
        PostProcessorData[] postProcessor;
        RendPass[] render;
        Layer layer = (Layer) ArraysKt___ArraysKt.getOrNull(this.coeData.getLayers(), this.layerIndex);
        if (layer != null && (render = layer.getRender()) != null) {
            int length = render.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                RendPass rendPass = render[i];
                int i3 = i2 + 1;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                this.uniformMapList.put(Integer.valueOf(i2), linkedHashMap);
                Iterator<T> it = rendPass.getUniforms().keySet().iterator();
                while (it.hasNext()) {
                    Uniform uniform = rendPass.getUniforms().get((String) it.next());
                    if (uniform != null) {
                        parseUniform(uniform, i2, linkedHashMap);
                    }
                }
                Effect[] effects = rendPass.getEffects();
                if (effects != null) {
                    for (Effect effect : effects) {
                        Iterator<Map.Entry<String, Uniform>> it2 = effect.getUniforms().entrySet().iterator();
                        while (it2.hasNext()) {
                            parseUniform(it2.next().getValue(), 0, linkedHashMap);
                        }
                    }
                }
                i++;
                i2 = i3;
            }
        }
        if (layer == null || (postProcessor = layer.getPostProcessor()) == null) {
            return;
        }
        for (PostProcessorData postProcessorData : postProcessor) {
            HashMap<String, ChannelData> map = this.uniformMapList.get(0);
            for (Map.Entry<String, Uniform> entry : postProcessorData.getProperties().entrySet()) {
                entry.getKey();
                Uniform value = entry.getValue();
                if (map != null) {
                    parseUniform(value, 0, map);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0156  */
    @Override // com.oplus.vfxsdk.common.IAnimator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onTriger(java.lang.String r21, boolean r22, kotlin.jvm.functions.Function0 r23) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.common.AbsAnimator.onTriger(java.lang.String, boolean, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void pauseAnim(String str) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.pauseAnim.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.pause();
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void playAnim(String str) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.playAnim.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.play();
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void playAnimTo(String str, final float f) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.playAnimTo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.playTo(f);
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void restartAnim(String str) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.restartAnim.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.restart(true);
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void seekAnimNext(String str) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.seekAnimNext.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.seekNext();
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void seekAnimTo(String str, final float f) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.seekAnimTo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.seekTo(f);
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void seekAnimToEnd(String str) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.seekAnimToEnd.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.seekToEnd();
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimEndListener(String str, final Function0 function0) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.setAnimEndListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.setAnimEndListener(function0);
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimMode(String str, final Animator.AnimMode animMode) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.setAnimMode.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.setMAnimMode(animMode);
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimUpdateListener(String str, final Function1 function1) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.setAnimUpdateListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.setAnimUpdateListener(function1);
            }
        });
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimatorEndCb(Function0 function0) {
        this.animatorEndCb = function0;
    }

    public final void setAnimatorMap(HashMap<String, Animator> map) {
        this.animatorMap = map;
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void setAnimatorStartCb(Function0 function0) {
        this.animatorStartCb = function0;
    }

    public final void setAnimatorType(AnimatorType animatorType) {
        this.animatorType = animatorType;
    }

    public final void setDefaultPassParam(ArrayList<Map<String, IParameter>> arrayList) {
        this.defaultPassParam = arrayList;
    }

    public final void setLinkProxy(ILinkProxy iLinkProxy) {
        this.iLinkProxy = iLinkProxy;
    }

    public final void setParameterCount(int i) {
        this.parameterCount = i;
    }

    public final void setStateAnimatorStartedCount(int i) {
        this.stateAnimatorStartedCount = i;
    }

    @Override // com.oplus.vfxsdk.common.IAnimator
    public void stopAnim(String str) {
        findAnimatorByKey(str, new Function1() { // from class: com.oplus.vfxsdk.common.AbsAnimator.stopAnim.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Animator) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Animator animator) {
                animator.stop();
            }
        });
    }

    public ChannelData getUniformData(int i, String str) {
        HashMap<String, ChannelData> map = this.uniformMapList.get(Integer.valueOf(i));
        if (map != null) {
            return map.get(str);
        }
        return null;
    }
}
