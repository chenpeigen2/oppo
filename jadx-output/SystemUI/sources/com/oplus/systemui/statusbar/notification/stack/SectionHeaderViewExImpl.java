package com.oplus.systemui.statusbar.notification.stack;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQsColorManagerEx;
import com.android.systemui.statusbar.notification.stack.SectionHeaderViewEx;
import com.oplus.systemui.blur.OplusQsColorManager;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.TextShadowUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SectionHeaderViewExImpl extends SectionHeaderViewEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SectionHeaderViewExImpl";
    private WeakReference<ImageView> clearButton;
    private final Context context;
    private final CoroutineScope coroutineScope;
    public final boolean isMiddleOrHighAnimLevel;
    private WeakReference<TextView> labelView;
    public float lastSectionHeaderAlpha = -1.0f;
    private final Lazy notificationMaterialColorEx;
    private final Lazy oplusQsColorManager;
    private final OplusQsColorManagerEx.QsColorStateObserver qsColorStateObserver;
    private Job reverseColorJob;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.stack.SectionHeaderViewExImpl$onAttachedToWindow$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.notification.stack.SectionHeaderViewExImpl$onAttachedToWindow$1$1, reason: invalid class name and collision with other inner class name */
        public final class C09141 implements FlowCollector {
            public /* synthetic */ SectionHeaderViewExImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "SectionHeaderViewExImpl-->".concat("isKeyguardReverseColor=" + zBooleanValue + ", update section header color"));
                }
                this.this$0.updateSectionHeaderColor();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SectionHeaderViewExImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsKeyguardReverseColor = ((NotificationMaterialColorEx) SectionHeaderViewExImpl.this.notificationMaterialColorEx.get()).isKeyguardReverseColor();
                SectionHeaderViewExImpl sectionHeaderViewExImpl = SectionHeaderViewExImpl.this;
                C09141 c09141 = new C09141();
                c09141.this$0 = sectionHeaderViewExImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsKeyguardReverseColor.collect(c09141, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public SectionHeaderViewExImpl(Lazy lazy, Context context, CoroutineScope coroutineScope, Lazy lazy2) {
        this.oplusQsColorManager = lazy;
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.notificationMaterialColorEx = lazy2;
        this.isMiddleOrHighAnimLevel = ScrimUtil.isMiddleOrHighAnimLevel(context, false);
        SectionHeaderViewExImpl$qsColorStateObserver$1 sectionHeaderViewExImpl$qsColorStateObserver$1 = new SectionHeaderViewExImpl$qsColorStateObserver$1();
        sectionHeaderViewExImpl$qsColorStateObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.qsColorStateObserver = sectionHeaderViewExImpl$qsColorStateObserver$1;
    }

    @Override // com.android.systemui.statusbar.notification.stack.SectionHeaderViewEx
    public void bindContents(TextView textView, ImageView imageView) {
        this.labelView = new WeakReference<>(textView);
        this.clearButton = new WeakReference<>(imageView);
        updateSectionHeaderColor();
    }

    @Override // com.android.systemui.statusbar.notification.stack.SectionHeaderViewEx
    public void checkIfNeedUpdateSectionHeaderBlurRadius(View view, float f) {
        float f2 = this.lastSectionHeaderAlpha;
        if (f == f2) {
            return;
        }
        if (f == 0.0f || f == 1.0f || Math.abs(f - f2) >= 0.003921569f) {
            this.lastSectionHeaderAlpha = f;
            if (this.isMiddleOrHighAnimLevel) {
                if (f <= 0.0f) {
                    view.setRenderEffect(null);
                } else {
                    float f3 = (1.0f - f) * 30.0f;
                    view.setRenderEffect(RenderEffect.createBlurEffect(f3, f3, Shader.TileMode.CLAMP));
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.SectionHeaderViewEx
    public final void onAttachedToWindow() {
        QsColorUtil.getQsColorState();
        ((OplusQsColorManager) this.oplusQsColorManager.get()).addQsColorStateObserver(this.qsColorStateObserver);
        Job job = this.reverseColorJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.reverseColorJob = BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(null), 2);
    }

    @Override // com.android.systemui.statusbar.notification.stack.SectionHeaderViewEx
    public final void onDetachedFromWindow() {
        ((OplusQsColorManager) this.oplusQsColorManager.get()).removeQsColorStateObserver(this.qsColorStateObserver);
        Job job = this.reverseColorJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.reverseColorJob = null;
    }

    @Override // com.android.systemui.statusbar.notification.stack.SectionHeaderViewEx
    public void setForegroundColor(TextView textView, ImageView imageView, int i, Context context) {
        updateSectionHeaderColor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.widget.ImageView] */
    @Override // com.android.systemui.statusbar.notification.stack.SectionHeaderViewEx
    public final void updateSectionHeaderColor() {
        WeakReference<TextView> weakReference = this.labelView;
        TextView textView = weakReference != null ? weakReference.get() : null;
        if (textView == null) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "labelView is null", null, 8);
            return;
        }
        WeakReference<ImageView> weakReference2 = this.clearButton;
        SectionHeaderClearButtonImageView sectionHeaderClearButtonImageView = weakReference2 != null ? weakReference2.get() : null;
        boolean zBooleanValue = ((Boolean) ((NotificationMaterialColorEx) this.notificationMaterialColorEx.get()).isKeyguardReverseColor().getValue()).booleanValue();
        Context context = this.context;
        if (zBooleanValue) {
            int color = context.getColor(R.color.notification_expand_header_text_reverse_color);
            int color2 = this.context.getColor(R.color.notification_expand_header_arrow_reverse_color);
            textView.setTextColor(color);
            TextShadowUtils.setInverseColorTextShadow(textView, true, 18.0f);
            if (sectionHeaderClearButtonImageView != null) {
                sectionHeaderClearButtonImageView.setImageTintList(ColorStateList.valueOf(color2));
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("updateSectionHeaderColor reverse text=", HexExtensionsKt.toHexString(color, HexFormat.Companion.getDefault()), "SectionHeaderViewExImpl-->", "SystemUi--Notification");
            }
        } else {
            boolean zIsGlobalThemeApplied = NotificationColorUtil.isGlobalThemeApplied(context);
            Context context2 = this.context;
            int color3 = zIsGlobalThemeApplied ? context2.getColor(R.color.status_bar_qs_footer_text_color) : context2.getColor(R.color.notification_expand_header_text_color);
            boolean zIsGlobalThemeApplied2 = NotificationColorUtil.isGlobalThemeApplied(this.context);
            Context context3 = this.context;
            int color4 = zIsGlobalThemeApplied2 ? context3.getColor(R.color.status_bar_qs_footer_text_color) : context3.getColor(R.color.notification_expand_header_arrow_color);
            textView.setTextColor(color3);
            TextShadowUtils.setInverseColorTextShadow(textView, false, 18.0f);
            if (sectionHeaderClearButtonImageView != null) {
                sectionHeaderClearButtonImageView.setImageTintList(ColorStateList.valueOf(color4));
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("updateSectionHeaderColor normal text=", HexExtensionsKt.toHexString(color3, HexFormat.Companion.getDefault()), "SectionHeaderViewExImpl-->", "SystemUi--Notification");
            }
        }
        SectionHeaderClearButtonImageView sectionHeaderClearButtonImageView2 = sectionHeaderClearButtonImageView instanceof SectionHeaderClearButtonImageView ? sectionHeaderClearButtonImageView : null;
        if (sectionHeaderClearButtonImageView2 != null) {
            sectionHeaderClearButtonImageView2.refreshMaterialBackground();
        }
    }
}
