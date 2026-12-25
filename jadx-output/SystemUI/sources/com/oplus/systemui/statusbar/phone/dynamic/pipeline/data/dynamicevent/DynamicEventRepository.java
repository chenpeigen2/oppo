package com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.dynamicevent;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DynamicEventRepository {
    public static final Companion Companion = new Companion();
    private static final String EXTRA_ANIM_TYPE = "animType";
    private static final String EXTRA_DESC = "desc";
    public static final String EXTRA_EVENT_TYPE = "eventType";
    private static final String EXTRA_ICON = "icon";
    private static final String EXTRA_IS_ICON_TNT = "isIconTnt";
    private static final String EXTRA_SHOW_TYPE = "showType";
    private static final String EXTRA_SLOT = "slot";
    private static final String EXTRA_TEXT = "text";
    private static final String TAG = "OplusSystemInfoRepository";
    private final MutableStateFlow _dynamicEventFlow;
    private final CoroutineScope bgScope;
    private final Context context;
    private final StateFlow dynamicEventFlow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.dynamicevent.DynamicEventRepository$updateDynamicEvent$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $eventType;
        final /* synthetic */ Bundle $extras;
        final /* synthetic */ String $pkgName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, String str, Bundle bundle, Continuation continuation) {
            super(2, continuation);
            this.$eventType = i;
            this.$pkgName = str;
            this.$extras = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DynamicEventRepository.this.new AnonymousClass1(this.$eventType, this.$pkgName, this.$extras, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DynamicEvent dynamicEvent = (DynamicEvent) DynamicEventRepository.this._dynamicEventFlow.getValue();
            if (dynamicEvent == null || (dynamicEvent.getEventType() == this.$eventType && Intrinsics.areEqual(dynamicEvent.getPkgName(), this.$pkgName))) {
                DynamicEvent dynamicEventAccess$createDynamicEvent = DynamicEventRepository.access$createDynamicEvent(DynamicEventRepository.this, this.$pkgName, this.$eventType, this.$extras);
                if (dynamicEventAccess$createDynamicEvent == null || dynamicEventAccess$createDynamicEvent.getShowType() == 4) {
                    DynamicEventRepository.this._dynamicEventFlow.setValue(null);
                    return Unit.INSTANCE;
                }
                DynamicEventRepository.this._dynamicEventFlow.setValue(dynamicEventAccess$createDynamicEvent);
                return Unit.INSTANCE;
            }
            String str = this.$pkgName;
            int i = this.$eventType;
            String pkgName = dynamicEvent.getPkgName();
            int eventType = dynamicEvent.getEventType();
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "updateDynamicEvent failed (state changed during parsing): new[", str, " ", "] old[");
            sbM4621m.append(pkgName);
            sbM4621m.append(" ");
            sbM4621m.append(eventType);
            sbM4621m.append("]");
            LogUtil.w$default(LogUtil.TAG_STATUSBAR, DynamicEventRepository.TAG, sbM4621m.toString(), null, 8);
            return Unit.INSTANCE;
        }
    }

    public DynamicEventRepository(Context context, CoroutineScope coroutineScope) {
        this.context = context;
        this.bgScope = coroutineScope;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._dynamicEventFlow = MutableStateFlow;
        this.dynamicEventFlow = MutableStateFlow;
    }

    public static final DynamicEvent access$createDynamicEvent(DynamicEventRepository dynamicEventRepository, String str, int i, Bundle bundle) {
        dynamicEventRepository.getClass();
        try {
            String string = bundle.getString(EXTRA_SLOT, "");
            boolean z = bundle.getBoolean(EXTRA_IS_ICON_TNT, true);
            int i2 = bundle.getInt(EXTRA_TEXT, 0);
            int i3 = bundle.getInt(EXTRA_DESC, 0);
            int i4 = bundle.getInt(EXTRA_SHOW_TYPE, 0);
            int i5 = bundle.getInt("animType", -1);
            Resources resourcesForApplication = dynamicEventRepository.context.getPackageManager().getResourcesForApplication(str);
            String string2 = i2 != 0 ? resourcesForApplication.getString(i2) : "";
            string2.getClass();
            String string3 = i3 != 0 ? resourcesForApplication.getString(i3) : "";
            string3.getClass();
            Icon icon = (Icon) bundle.getParcelable(EXTRA_ICON, Icon.class);
            Drawable drawableLoadDrawable = icon != null ? icon.loadDrawable(dynamicEventRepository.context) : null;
            if (i4 != 0 && i4 != 1 && i4 != 2 && i4 != 3) {
                LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, "createDynamicEvent: showType is invalid", null, 8);
                return null;
            }
            if (drawableLoadDrawable == null) {
                LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, "createDynamicEvent: drawable is null", null, 8);
                return null;
            }
            DynamicEvent dynamicEvent = new DynamicEvent(i, string2, string3, i4, drawableLoadDrawable, z, i5, str);
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "createDynamicEvent: " + string + " " + dynamicEvent, null, 8);
            return dynamicEvent;
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("createDynamicEvent error! exception=", thM), null, 8);
            }
            return null;
        }
    }

    public final StateFlow getDynamicEventFlow() {
        return this.dynamicEventFlow;
    }

    public final void updateDynamicEvent(String str, int i, Bundle bundle) {
        BuildersKt.launch$default(this.bgScope, null, null, new AnonymousClass1(i, str, bundle, null), 3);
    }
}
