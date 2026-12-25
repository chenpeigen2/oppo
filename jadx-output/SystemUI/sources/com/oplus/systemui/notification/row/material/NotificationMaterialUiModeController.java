package com.oplus.systemui.notification.row.material;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.widget.CallLayout;
import com.android.internal.widget.ConversationLayout;
import com.android.systemui.InitController;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerExt;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpNotificationInteractor;
import com.oplus.systemui.utils.OplusContrastColorUtil;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMaterialUiModeController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationMaterialUiModeController";
    private final CoroutineScope coroutineScope;
    private final InitController initController;
    private final Lazy materialColorModeController;
    private final Lazy notificationMaterialColorEx;
    private final Lazy nssl;
    private final Lazy oplusHeadsUpInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialUiModeController$start$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ NotificationMaterialUiModeController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialUiModeController$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C07811 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationMaterialUiModeController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialUiModeController$start$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            final class C07821 extends SuspendLambda implements Function3 {
                /* synthetic */ boolean Z$0;
                /* synthetic */ boolean Z$1;
                int label;
                final /* synthetic */ NotificationMaterialUiModeController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07821(NotificationMaterialUiModeController notificationMaterialUiModeController, Continuation continuation) {
                    super(3, continuation);
                    this.this$0 = notificationMaterialUiModeController;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                    C07821 c07821 = new C07821(this.this$0, (Continuation) obj3);
                    c07821.Z$0 = zBooleanValue;
                    c07821.Z$1 = zBooleanValue2;
                    return c07821.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    boolean z2 = this.Z$1;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("darkMode=", ", isKeyguardReverseColor=", "NotificationMaterialUiModeController-->", z, z2));
                    }
                    if (((NotificationStackScrollLayout) this.this$0.nssl.get()).isAttachedToWindow()) {
                        NotificationMaterialUiModeController.access$notifyUiModeChanged(this.this$0);
                    }
                    NotificationMaterialUiModeController.access$updateHeadsUpUiMode(this.this$0);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07811(NotificationMaterialUiModeController notificationMaterialUiModeController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationMaterialUiModeController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07811(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07811) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowCombine = FlowKt.combine(((NotificationMaterialColorModeController) this.this$0.materialColorModeController.get()).getDarkMode(), ((NotificationMaterialColorEx) this.this$0.notificationMaterialColorEx.get()).isKeyguardReverseColor(), new C07821(this.this$0, null));
                    this.label = 1;
                    if (FlowKt.collect(flowCombine, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            BuildersKt.launch$default(this.this$0.coroutineScope, Dispatchers.getMain(), null, new C07811(this.this$0, null), 2);
        }
    }

    public NotificationMaterialUiModeController(Lazy lazy, Lazy lazy2, CoroutineScope coroutineScope, InitController initController, Lazy lazy3, Lazy lazy4) {
        this.materialColorModeController = lazy;
        this.nssl = lazy2;
        this.coroutineScope = coroutineScope;
        this.initController = initController;
        this.oplusHeadsUpInteractor = lazy3;
        this.notificationMaterialColorEx = lazy4;
    }

    public static final void access$notifyUiModeChanged(NotificationMaterialUiModeController notificationMaterialUiModeController) {
        List<ExpandableNotificationRow> attachedChildren;
        for (View view : ConvenienceExtensionsKt.getChildren((ViewGroup) notificationMaterialUiModeController.nssl.get())) {
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
                    if (childrenContainer != null && (attachedChildren = childrenContainer.getAttachedChildren()) != null) {
                        for (ExpandableNotificationRow expandableNotificationRow2 : attachedChildren) {
                            NotificationEntry entry = expandableNotificationRow2.getEntry();
                            if (entry != null && entry.containsCustomViews()) {
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("dispatchUiModeChanged: key=", expandableNotificationRow2.getKey(), "NotificationMaterialUiModeController-->", "SystemUi--Notification");
                                }
                                expandableNotificationRow2.onUiModeChanged();
                            }
                        }
                    }
                } else {
                    NotificationEntry entry2 = expandableNotificationRow.getEntry();
                    if (entry2 != null && entry2.containsCustomViews()) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("dispatchUiModeChanged: key=", expandableNotificationRow.getKey(), "NotificationMaterialUiModeController-->", "SystemUi--Notification");
                        }
                        expandableNotificationRow.onUiModeChanged();
                    }
                }
            }
        }
    }

    public static final void access$updateHeadsUpUiMode(NotificationMaterialUiModeController notificationMaterialUiModeController) {
        ExpandableNotificationRow row;
        NotificationEntry notificationEntryHeadsUpEntry = ((OplusHeadsUpNotificationInteractor) notificationMaterialUiModeController.oplusHeadsUpInteractor.get()).headsUpEntry();
        if (notificationEntryHeadsUpEntry == null || (row = notificationEntryHeadsUpEntry.getRow()) == null) {
            return;
        }
        NotificationEntry entry = row.getEntry();
        if (entry == null || !entry.containsCustomViews()) {
            ((NotificationMaterialColorEx) notificationMaterialUiModeController.notificationMaterialColorEx.get()).applyColorModeForHeadsUp(row, true, false);
        } else {
            row.onUiModeChanged();
        }
    }

    public final void start() {
        InitController initController = this.initController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        initController.addPostInitTask(anonymousClass1);
    }

    public final void updateColorOnModeChanged(Context context, ExpandableNotificationRow expandableNotificationRow, NotificationBlurMode notificationBlurMode) {
        int notificationIconBgColor;
        StatusBarNotification sbn;
        NotificationChildrenContainer childrenContainer;
        NotificationChildrenContainerExt ext;
        if (expandableNotificationRow.mIsSummaryWithChildren && (childrenContainer = expandableNotificationRow.getChildrenContainer()) != null && (ext = childrenContainer.getExt()) != null) {
            ext.updatePillBgAndNumberColor();
        }
        notificationBlurMode.getClass();
        if (notificationBlurMode == NotificationBlurMode.HEADS_UP_MATERIAL_LIGHT || notificationBlurMode == NotificationBlurMode.HEADS_UP_MATERIAL_DARK) {
            notificationIconBgColor = NotificationMaterialColorConfig.INSTANCE.getNotificationIconBgColor();
        } else {
            OplusContrastColorUtil oplusContrastColorUtil = OplusContrastColorUtil.getInstance(context);
            EntryAdapter entryAdapter = expandableNotificationRow.getEntryAdapter();
            Notification notification = (entryAdapter == null || (sbn = entryAdapter.getSbn()) == null) ? null : sbn.getNotification();
            oplusContrastColorUtil.getClass();
            if (context == null) {
                notificationIconBgColor = 0;
            } else if (notification == null || !notification.isColorized()) {
                notificationIconBgColor = context.getColor(R.color.safe_mode_text);
            } else {
                notificationIconBgColor = notification.color;
                if (notificationIconBgColor == 0) {
                    notificationIconBgColor = context.getColor(R.color.ratingbar_background_material);
                }
            }
        }
        NotificationContentView[] layouts = expandableNotificationRow.getLayouts();
        if (layouts != null) {
            for (NotificationContentView notificationContentView : layouts) {
                for (ConversationLayout conversationLayout : notificationContentView.getAllViews()) {
                    if (conversationLayout instanceof ConversationLayout) {
                        conversationLayout.setNotificationBackgroundColor(notificationIconBgColor);
                    } else if (conversationLayout instanceof CallLayout) {
                        ((CallLayout) conversationLayout).setNotificationBackgroundColor(notificationIconBgColor);
                    }
                }
            }
        }
    }
}
