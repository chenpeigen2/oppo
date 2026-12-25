package com.coe.syseffect;

import android.content.Context;
import android.util.Log;
import android.view.Choreographer;
import android.view.SurfaceControl;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.oplus.vfxsdk.common.AnimEndListener;
import com.oplus.vfxsdk.common.AnimLine;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.AnimatorNative;
import com.oplus.vfxsdk.common.AnimatorValue;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.COEExpressions;
import com.oplus.vfxsdk.common.COELoader;
import com.oplus.vfxsdk.common.ChannelData;
import com.oplus.vfxsdk.common.RenderUpdateListener;
import com.oplus.vfxsdk.common.Utils;
import com.oplus.vfxsdk.common.api.ILinkProxy;
import com.oplus.vfxsdk.common.api.IPlayAnimator;
import com.oplus.vfxsdk.common.api.IPlayer;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.MatcherMatchResult$groups$1;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class COESysEffect extends COELoader implements IPlayAnimator {
    private final Regex INDEX_REGEX;
    private final String TAG;
    private HashMap<String, Animator> animatorMap;
    private AnimatorNative animatorNative;
    private final Context context;
    public float density;
    private Choreographer.FrameCallback frameCb;
    private final Map<String, List<Function1>> notifiers;
    private RenderUpdateListener renderUpdateListener;
    private SurfaceControl surfaceControl;
    private SurfaceControl.Transaction transaction;
    private VFXMethodWrapper vFXMethodWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coe.syseffect.COESysEffect$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Choreographer.FrameCallback {
        public /* synthetic */ COESysEffect this$0;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            if (!this.this$0.renderUpdateListener.getPlayingAnim().isEmpty()) {
                Choreographer.getInstance().postFrameCallback(this);
            }
            this.this$0.renderUpdateListener.onUpdate(j / 1.0E9d);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class LinkProxyImpl implements ILinkProxy {
        private final Map<String, List<Function1>> notifiers;

        public LinkProxyImpl(Map<String, List<Function1>> map) {
            this.notifiers = map;
        }

        @Override // com.oplus.vfxsdk.common.api.ILinkProxy
        public IPlayer getById(int i) {
            return null;
        }

        public final Map<String, List<Function1>> getNotifiers() {
            return this.notifiers;
        }

        @Override // com.oplus.vfxsdk.common.api.ILinkProxy
        public void notify(String str, String str2) {
            List<Function1> list = this.notifiers.get(str);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(str2 == null ? "" : str2);
                }
            }
        }
    }

    public COESysEffect(Context context) {
        super(context);
        this.context = context;
        this.TAG = "VFX:COESysEffect";
        this.INDEX_REGEX = new Regex("^(.+)\\.\\[(\\d+)\\]\\.([^.]*)$");
        this.animatorMap = new HashMap<>();
        this.notifiers = new LinkedHashMap();
        this.transaction = new SurfaceControl.Transaction();
        this.vFXMethodWrapper = new VFXMethodWrapper();
        this.density = context.getResources().getDisplayMetrics().density;
        this.renderUpdateListener = new RenderUpdateListener(new Function0() { // from class: com.coe.syseffect.COESysEffect.1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                COESysEffect.this.flush();
                return Unit.INSTANCE;
            }
        });
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.frameCb = anonymousClass2;
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void addAnimEndListener(String str, AnimEndListener animEndListener) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.addAnimEndListener(animEndListener);
        }
    }

    public final void addNotify(String str, Function1 function1) {
        synchronized (this.notifiers) {
            try {
                Map<String, List<Function1>> map = this.notifiers;
                List<Function1> arrayList = map.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(str, arrayList);
                }
                arrayList.add(function1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void flush() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AnimatorNative animatorNative = this.animatorNative;
        if (animatorNative != null) {
            for (Map.Entry<Integer, HashMap<String, ChannelData>> entry : animatorNative.getUniformMaps().entrySet()) {
                entry.getKey().intValue();
                HashMap<String, ChannelData> value = entry.getValue();
                if (this.surfaceControl != null) {
                    ArrayList arrayList = new ArrayList();
                    ChannelData channelData = value.get("sys_effect");
                    arrayList.add((Float) (channelData != null ? channelData.getValues() : null));
                    ChannelData channelData2 = value.get("sys_parameter_id");
                    arrayList.add((Float) (channelData2 != null ? channelData2.getValues() : null));
                    arrayList.add(Float.valueOf(this.renderUpdateListener.getPlayingAnim().isEmpty() ? 0.0f : 1.0f));
                    ChannelData channelData3 = value.get("sys_action");
                    arrayList.add((Float) (channelData3 != null ? channelData3.getValues() : null));
                    ChannelData channelData4 = value.get("sys_parameter");
                    arrayList.add((Float) (channelData4 != null ? channelData4.getValues() : null));
                    arrayList.add(Float.valueOf(System.nanoTime() / 1.0E9f));
                    Iterator<Map.Entry<String, ChannelData>> it = value.entrySet().iterator();
                    while (true) {
                        int i = 0;
                        if (it.hasNext()) {
                            Map.Entry<String, ChannelData> next = it.next();
                            String key = next.getKey();
                            ChannelData value2 = next.getValue();
                            if (Intrinsics.areEqual(key, "u_density")) {
                                arrayList.add(Float.valueOf(this.density));
                            } else if (!StringsKt__StringsJVMKt.startsWith(key, "sys_", false) && value2.getValues() != null) {
                                switch (value2.getType().ordinal()) {
                                    case 0:
                                        arrayList.add(Float.valueOf(((float[]) value2.getValues())[0]));
                                        arrayList.add(Float.valueOf(((float[]) value2.getValues())[1]));
                                        break;
                                    case 1:
                                        arrayList.add(Float.valueOf(((float[]) value2.getValues())[0]));
                                        arrayList.add(Float.valueOf(((float[]) value2.getValues())[1]));
                                        arrayList.add(Float.valueOf(((float[]) value2.getValues())[2]));
                                        break;
                                    case 2:
                                    case 3:
                                        arrayList.add(Float.valueOf(((float[]) value2.getValues())[0]));
                                        arrayList.add(Float.valueOf(((float[]) value2.getValues())[1]));
                                        arrayList.add(Float.valueOf(((float[]) value2.getValues())[2]));
                                        arrayList.add(Float.valueOf(((float[]) value2.getValues())[3]));
                                        break;
                                    case 4:
                                        arrayList.add((Float) value2.getValues());
                                        break;
                                    case 5:
                                    case 6:
                                        arrayList.add((Float) value2.getValues());
                                        break;
                                    default:
                                        Log.e(this.TAG, "Unsupported uniform type: " + value2.getType());
                                        break;
                                }
                            }
                        } else if (!arrayList.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(arrayList);
                            SurfaceControl surfaceControl = this.surfaceControl;
                            if (surfaceControl != null) {
                                this.vFXMethodWrapper.setVfxParams(this.transaction, surfaceControl, arrayList2);
                            }
                            if (Utils.Companion.getDebugLog()) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("params size: " + arrayList.size() + ",");
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    sb.append(((Number) obj).floatValue());
                                    sb.append(",");
                                }
                                Log.d(this.TAG, "params: " + ((Object) sb));
                            }
                        } else if (Utils.Companion.getDebugLog()) {
                            Log.e(this.TAG, "params is empty");
                        }
                    }
                } else if (Utils.Companion.getDebugLog()) {
                    Log.e(this.TAG, "need setSurfaceControl before play anim");
                }
            }
        }
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public List<String> getAnimKeys() {
        return CollectionsKt___CollectionsKt.toList(this.animatorMap.keySet());
    }

    public final Regex getINDEX_REGEX() {
        return this.INDEX_REGEX;
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public boolean isAnimPause(String str) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            return animator.isPause();
        }
        return false;
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public boolean isAnimPlay(String str) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            return animator.isPlay();
        }
        return false;
    }

    @Override // com.oplus.vfxsdk.common.COELoader
    public void loadScene(COEData cOEData, boolean z, boolean z2) {
        AnimatorNative animatorNative = new AnimatorNative(cOEData, 0);
        COESysEffect$loadScene$1$1 cOESysEffect$loadScene$1$1 = new COESysEffect$loadScene$1$1();
        cOESysEffect$loadScene$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorNative.setUpdate(cOESysEffect$loadScene$1$1);
        animatorNative.initUniformMap();
        this.animatorNative = animatorNative;
        if (cOEData.getAnimParams() != null) {
            HashMap<String, AnimatorValue> animParams = cOEData.getAnimParams();
            animParams.getClass();
            COEExpressions expressions = cOEData.getExpressions();
            LinkProxyImpl linkProxyImpl = new LinkProxyImpl(this.notifiers);
            for (Map.Entry<String, AnimatorValue> entry : animParams.entrySet()) {
                Animator animator = new Animator(entry.getValue(), expressions, linkProxyImpl);
                for (AnimLine animLine : entry.getValue().getAnimLines()) {
                    MatchResult matchResultMatchEntire = this.INDEX_REGEX.matchEntire(animLine.getKey());
                    if (matchResultMatchEntire != null && matchResultMatchEntire.getGroups().size() == 3) {
                        String.valueOf(((MatcherMatchResult$groups$1) matchResultMatchEntire.getGroups()).get(2));
                    }
                    Object objM = StringsKt__StringsKt.contains((CharSequence) animLine.getKey(), (CharSequence) ".", false) ? CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, StringsKt__StringsKt.split$default(animLine.getKey(), new String[]{"."}, 0, 6)) : animLine.getKey();
                    AnimatorNative animatorNative2 = this.animatorNative;
                    if (animatorNative2 != null && ((CharSequence) objM).length() > 0) {
                        animatorNative2.bindAnimLine(animLine, animatorNative2.getUpdate(), animatorNative2.getPop());
                    }
                }
                animator.init();
                this.animatorMap.put(entry.getValue().getName(), animator);
            }
        }
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void pauseAnim(String str) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.pause();
        }
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void playAnim(String str) {
        Fragment$5$$ExternalSyntheticOutline0.m("playAnim: ", str, this.TAG);
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.play(false);
            this.renderUpdateListener.addUpdate(animator);
            Choreographer.getInstance().postFrameCallback(this.frameCb);
        }
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void playAnimTo(String str, float f) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.playTo(f);
        }
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void removeAnimEndListener(String str, AnimEndListener animEndListener) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.removeAnimEndListener(animEndListener);
        }
    }

    public final void removeNotify(String str) {
        synchronized (this.notifiers) {
            this.notifiers.remove(str);
        }
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void restartAnim(String str) {
        Fragment$5$$ExternalSyntheticOutline0.m("restartAnim: ", str, this.TAG);
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.restart(false);
            this.renderUpdateListener.addUpdate(animator);
            Choreographer.getInstance().postFrameCallback(this.frameCb);
        }
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void seekAnimNext(String str) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.seekNext();
        }
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void seekAnimTo(String str, double d) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.seekTo(d);
        }
        flush();
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void seekAnimToEnd(String str) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.seekToEnd();
        }
        flush();
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void setAnimEndListener(String str, Function0 function0) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            animator.setAnimEndListener(function0);
        }
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void setAnimMode(String str, Animator.AnimMode animMode) {
        Animator animator = this.animatorMap.get(str);
        if (animator == null) {
            return;
        }
        animator.setMAnimMode(animMode);
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void setAnimUpdateListener(String str, Function1 function1) {
    }

    public final void setDensity(float f) {
        this.density = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setParameter(final String str, T... tArr) {
        if (str != null) {
            AnimatorNative animatorNative = this.animatorNative;
            ChannelData channelData = animatorNative != null ? (ChannelData) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(animatorNative.getUniformMaps().entrySet()), new Function1() { // from class: com.coe.syseffect.COESysEffect$getUniformData$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final ChannelData invoke(Map.Entry<Integer, HashMap<String, ChannelData>> entry) {
                    return entry.getValue().get(str);
                }
            })) : null;
            if (channelData == null) {
                return;
            }
            channelData.setUpdateDirty(true);
            int length = tArr.length;
            if (length != 0) {
                int i = 0;
                if (length == 1) {
                    channelData.setV(tArr[0]);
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
                    channelData.setV(iArr);
                    return;
                }
                if (objArr instanceof Float) {
                    float[] fArr = new float[tArr.length];
                    int length3 = tArr.length;
                    while (i < length3) {
                        fArr[i] = ((Float) tArr[i]).floatValue();
                        i++;
                    }
                    channelData.setV(fArr);
                }
            }
        }
    }

    public final void setSurfaceControl(SurfaceControl surfaceControl) {
        this.surfaceControl = surfaceControl;
    }

    public final void stopAllAnim() {
        Iterator<Animator> it = this.renderUpdateListener.getPlayingAnim().iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            next.stop();
            this.renderUpdateListener.removeUpdate(next);
        }
        this.renderUpdateListener.getPlayingAnim().clear();
    }

    @Override // com.oplus.vfxsdk.common.api.IPlayAnimator
    public void stopAnim(String str) {
        Animator animator = this.animatorMap.get(str);
        if (animator != null) {
            this.renderUpdateListener.removeUpdate(animator);
            animator.stop();
        }
    }
}
