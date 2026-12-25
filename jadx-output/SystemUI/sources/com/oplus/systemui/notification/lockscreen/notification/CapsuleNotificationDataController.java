package com.oplus.systemui.notification.lockscreen.notification;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.shared.MetricKt;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickapp.SnapchatApp;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerControllerImpl;
import com.oplus.systemui.notification.row.oplusgroup.GroupIconManager;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.util.MCSUtil;
import com.oplus.systemui.utils.OplusContrastColorUtil;
import com.oplusos.systemui.common.blurability.DebugTool;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleNotificationDataController implements Dumpable, NotifCollectionListener {
    private static final String METRIC_CONTENT_SEPARATOR = " · ";
    private static final String METRIC_LABEL_VALUE_SEPARATOR = ":";
    private static final String TAG = "CapsuleNotificationDataController";
    private final Lazy aggregateIcon$delegate;
    private final dagger.Lazy capsuleContainerController;
    private final Lazy colorUtil$delegate;
    private final CapsuleNotificationDataController$configurationCallback$1 configurationCallback;
    private final dagger.Lazy configurationController;
    private final Context context;
    private CapsuleNotificationContainerView currentContainer;
    private final dagger.Lazy dumpManager;
    public boolean hasEnterKeyguard;
    public boolean hasExitKeyguard;
    private final Map<String, Integer> iconInfoCache = new LinkedHashMap();
    private final dagger.Lazy iconManager;
    public boolean isNewNotificationPinned;
    public boolean isSystemStateListenersRegistered;
    private String key;
    private final dagger.Lazy keyguardStateController;
    private CapsuleNotificationInnerData lastAggregateData;
    private List<? extends PipelineEntry> lastEntries;
    private Boolean lastKeyguardShowing;
    private final dagger.Lazy lockScreenExtStateController;
    private final dagger.Lazy mPrivacyHelper;
    private final dagger.Lazy mainHandler;
    private final CoroutineScope mainScope;
    private final dagger.Lazy mediaPlayerDataHelper;
    private final dagger.Lazy notificationActivityStarter;
    private final dagger.Lazy notificationResolverEx;
    private NotificationEntry pendingNewNotification;
    private final dagger.Lazy pipeline;
    public long preLatestPostTime;
    private final Mutex refreshMutex;
    public int textColor;
    public static final Companion Companion = new Companion();
    private static final Set<String> PACKAGES_ALLOW_NOTIF_UPDATE = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.tencent.mm", "com.tencent.mobileqq", "com.ss.android.ugc.aweme", "com.xingin.xhs", "com.sina.weibo", "cn.soulapp.android", "com.realmecomm.app", "com.tencent.gamehelper.smoba", "com.meta.box", "com.tencent.gamehelper.pg", "com.huanyou.haituan", "com.immomo.momo", "com.baidu.tieba", "com.oneplus.bbs", "com.whatsapp", "com.facebook.katana", "com.instagram.android", "com.facebook.orca", SnapchatApp.PACKAGE_NAME_SNAPCHAT, "com.ss.android.ugc.trill", "org.telegram.messenger", "com.facebook.lite", "com.whatsapp.w4b", "com.pinterest", "com.zhiliaoapp.musically.go", "us.zoom.videomeetings", "com.imo.android.imoim", "com.twitter.android", "in.mohalla.sharechat", "jp.naver.line.android", "com.zing.zalo", "com.cardfeed.video_public", "com.viber.voip", "com.discord"});
    private static final Set<String> PACKAGES_USE_APP_ICON = SetsKt__SetsJVMKt.setOf("com.microsoft.appmanager");
    private static final Set<String> PACKAGES_FORCE_USE_SMALL_ICON = SetsKt__SetsJVMKt.setOf("com.coloros.calendar");
    private static final Set<String> PACKAGES_SELF_PLATED_SMALL_ICON = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.android.connectivity.resources", "com.google.android.apps.setupwizard.searchselector"});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class CapsuleNotificationReportData {
        public final int count;
        public final boolean isIconShow;
        private final String pkg;

        public CapsuleNotificationReportData(String str, int i, boolean z) {
            this.pkg = str;
            this.count = i;
            this.isIconShow = z;
        }

        public final String component1() {
            return this.pkg;
        }

        public final CapsuleNotificationReportData copy(String str, int i, boolean z) {
            return new CapsuleNotificationReportData(str, i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CapsuleNotificationReportData)) {
                return false;
            }
            CapsuleNotificationReportData capsuleNotificationReportData = (CapsuleNotificationReportData) obj;
            return Intrinsics.areEqual(this.pkg, capsuleNotificationReportData.pkg) && this.count == capsuleNotificationReportData.count && this.isIconShow == capsuleNotificationReportData.isIconShow;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getPkg() {
            return this.pkg;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isIconShow) + MonoSpline$$ExternalSyntheticOutline0.m(this.count, this.pkg.hashCode() * 31, 31);
        }

        public String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.count, "CapsuleNotificationReportData(pkg=", this.pkg, ", count=", ", isIconShow="), this.isIconShow);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class CardType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CardType[] $VALUES;
        public static final CardType AGGREGATE;
        public static final CardType GROUP;
        public static final CardType SINGLE;
        public static final CardType SINGLE_MESSAGE;

        static {
            CardType cardType = new CardType("SINGLE", 0);
            SINGLE = cardType;
            CardType cardType2 = new CardType("SINGLE_MESSAGE", 1);
            SINGLE_MESSAGE = cardType2;
            CardType cardType3 = new CardType("GROUP", 2);
            GROUP = cardType3;
            CardType cardType4 = new CardType("AGGREGATE", 3);
            AGGREGATE = cardType4;
            CardType[] cardTypeArr = {cardType, cardType2, cardType3, cardType4};
            $VALUES = cardTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static CardType valueOf(String str) {
            return (CardType) Enum.valueOf(CardType.class, str);
        }

        public static CardType[] values() {
            return (CardType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class RefreshReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RefreshReason[] $VALUES;
        public static final RefreshReason MEDIA_CHANGE;
        public static final RefreshReason NOTIFICATION_CHANGE;

        static {
            RefreshReason refreshReason = new RefreshReason("NOTIFICATION_CHANGE", 0);
            NOTIFICATION_CHANGE = refreshReason;
            RefreshReason refreshReason2 = new RefreshReason("MEDIA_CHANGE", 1);
            MEDIA_CHANGE = refreshReason2;
            RefreshReason[] refreshReasonArr = {refreshReason, refreshReason2};
            $VALUES = refreshReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(refreshReasonArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static RefreshReason valueOf(String str) {
            return (RefreshReason) Enum.valueOf(RefreshReason.class, str);
        }

        public static RefreshReason[] values() {
            return (RefreshReason[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$buildIconData$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            CapsuleNotificationDataController capsuleNotificationDataController = CapsuleNotificationDataController.this;
            Companion companion = CapsuleNotificationDataController.Companion;
            return capsuleNotificationDataController.buildIconData(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$buildSingleNotificationData$1, reason: invalid class name and case insensitive filesystem */
    final class C21191 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C21191(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            CapsuleNotificationDataController capsuleNotificationDataController = CapsuleNotificationDataController.this;
            Companion companion = CapsuleNotificationDataController.Companion;
            return capsuleNotificationDataController.buildSingleNotificationData(null, null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$getIconData$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C21201 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C21201(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            CapsuleNotificationDataController capsuleNotificationDataController = CapsuleNotificationDataController.this;
            Companion companion = CapsuleNotificationDataController.Companion;
            return capsuleNotificationDataController.getIconData(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$handleNewNotification$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21211 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21211(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            CapsuleNotificationDataController capsuleNotificationDataController = CapsuleNotificationDataController.this;
            Companion companion = CapsuleNotificationDataController.Companion;
            return capsuleNotificationDataController.handleNewNotification(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$refreshCapsuleData$1, reason: invalid class name and case insensitive filesystem */
    final class C21221 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C21221(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CapsuleNotificationDataController.this.refreshCapsuleData(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$registerSystemStateListeners$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C21231 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$registerSystemStateListeners$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes3.dex */
        public final class C07671 implements FlowCollector {
            public /* synthetic */ CapsuleNotificationDataController this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                CapsuleNotificationDataController capsuleNotificationDataController = this.this$0;
                capsuleNotificationDataController.textColor = zBooleanValue ? -16777216 : -1;
                CapsuleNotificationContainerView capsuleNotificationContainerView = capsuleNotificationDataController.currentContainer;
                if (capsuleNotificationContainerView != null) {
                    int textColor = capsuleNotificationDataController.getTextColor();
                    int childCount = capsuleNotificationContainerView.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = capsuleNotificationContainerView.getChildAt(i);
                        CapsuleNotificationCardView capsuleNotificationCardView = childAt instanceof CapsuleNotificationCardView ? (CapsuleNotificationCardView) childAt : null;
                        if (capsuleNotificationCardView != null) {
                            capsuleNotificationCardView.applyTextColor(textColor);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public C21231(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CapsuleNotificationDataController.this.new C21231(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21231) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsKeyguardLightColor = ((NotificationCapsuleContainerControllerImpl) CapsuleNotificationDataController.this.capsuleContainerController.get()).isKeyguardLightColor();
                CapsuleNotificationDataController capsuleNotificationDataController = CapsuleNotificationDataController.this;
                C07671 c07671 = new C07671();
                c07671.this$0 = capsuleNotificationDataController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsKeyguardLightColor.collect(c07671, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$registerSystemStateListeners$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ CapsuleNotificationDataController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            CapsuleNotificationDataController capsuleNotificationDataController = this.this$0;
            KeyguardStateController keyguardStateController = (KeyguardStateController) capsuleNotificationDataController.keyguardStateController.get();
            if (keyguardStateController != null) {
                boolean z = ((KeyguardStateControllerImpl) keyguardStateController).mShowing;
                Boolean bool = capsuleNotificationDataController.lastKeyguardShowing;
                capsuleNotificationDataController.lastKeyguardShowing = Boolean.valueOf(z);
                if (Intrinsics.areEqual(bool, Boolean.FALSE) && z) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "CapsuleNotificationDataController-->enter keyguard: mark hasEnterKeyguard = true, should suppress first show anim");
                    }
                    capsuleNotificationDataController.hasEnterKeyguard = true;
                    Handler handler = (Handler) capsuleNotificationDataController.mainHandler.get();
                    if (handler != null) {
                        CapsuleNotificationDataController$registerSystemStateListeners$2$onKeyguardShowingChanged$2 capsuleNotificationDataController$registerSystemStateListeners$2$onKeyguardShowingChanged$2 = new CapsuleNotificationDataController$registerSystemStateListeners$2$onKeyguardShowingChanged$2();
                        capsuleNotificationDataController$registerSystemStateListeners$2$onKeyguardShowingChanged$2.this$0 = capsuleNotificationDataController;
                        VarHandle.storeStoreFence();
                        handler.postDelayed(capsuleNotificationDataController$registerSystemStateListeners$2$onKeyguardShowingChanged$2, 3000L);
                    }
                }
                if (!Intrinsics.areEqual(bool, Boolean.TRUE) || z) {
                    return;
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "CapsuleNotificationDataController-->exit keyguard: mark hasExitKeyguard = true");
                }
                capsuleNotificationDataController.hasExitKeyguard = true;
            }
        }
    }

    public CapsuleNotificationDataController(Context context, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, dagger.Lazy lazy6, dagger.Lazy lazy7, dagger.Lazy lazy8, dagger.Lazy lazy9, dagger.Lazy lazy10, dagger.Lazy lazy11, CoroutineScope coroutineScope, dagger.Lazy lazy12) {
        this.context = context;
        this.notificationResolverEx = lazy;
        this.lockScreenExtStateController = lazy2;
        this.mPrivacyHelper = lazy3;
        this.capsuleContainerController = lazy4;
        this.configurationController = lazy5;
        this.iconManager = lazy6;
        this.notificationActivityStarter = lazy7;
        this.dumpManager = lazy8;
        this.mediaPlayerDataHelper = lazy9;
        this.pipeline = lazy10;
        this.keyguardStateController = lazy11;
        this.mainScope = coroutineScope;
        this.mainHandler = lazy12;
        CapsuleNotificationDataController$$ExternalSyntheticLambda0 capsuleNotificationDataController$$ExternalSyntheticLambda0 = new CapsuleNotificationDataController$$ExternalSyntheticLambda0(0);
        capsuleNotificationDataController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.aggregateIcon$delegate = LazyKt__LazyJVMKt.lazy(capsuleNotificationDataController$$ExternalSyntheticLambda0);
        CapsuleNotificationDataController$$ExternalSyntheticLambda0 capsuleNotificationDataController$$ExternalSyntheticLambda02 = new CapsuleNotificationDataController$$ExternalSyntheticLambda0(1);
        capsuleNotificationDataController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.colorUtil$delegate = LazyKt__LazyJVMKt.lazy(capsuleNotificationDataController$$ExternalSyntheticLambda02);
        this.key = CapsuleNotificationData.CAPSULE_NOTIF_KEY_PREFIX;
        this.refreshMutex = MutexKt.Mutex(false);
        this.lastEntries = CollectionsKt__CollectionsKt.emptyList();
        this.textColor = -1;
        CapsuleNotificationDataController$configurationCallback$1 capsuleNotificationDataController$configurationCallback$1 = new CapsuleNotificationDataController$configurationCallback$1();
        capsuleNotificationDataController$configurationCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationCallback = capsuleNotificationDataController$configurationCallback$1;
    }

    public static List generateCapsuleNotificationReportData(List list, NotificationIconData notificationIconData) {
        StatusBarNotification sbn;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                NotificationEntry summary = groupEntry.getSummary();
                String packageName = (summary == null || (sbn = summary.getSbn()) == null) ? null : sbn.getPackageName();
                if (packageName != null) {
                    linkedHashMap.put(packageName, Integer.valueOf(((Number) linkedHashMap.getOrDefault(packageName, 0)).intValue() + groupEntry.getUntruncatedChildCount()));
                }
            } else if (pipelineEntry instanceof NotificationEntry) {
                String packageName2 = ((NotificationEntry) pipelineEntry).getSbn().getPackageName();
                packageName2.getClass();
                linkedHashMap.put(packageName2, Integer.valueOf(((Number) linkedHashMap.getOrDefault(packageName2, 0)).intValue() + 1));
            }
        }
        String packageName3 = notificationIconData.getPackageName();
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            arrayList.add(new CapsuleNotificationReportData(str, ((Number) entry.getValue()).intValue(), Intrinsics.areEqual(str, packageName3)));
        }
        return arrayList;
    }

    public static String generateKeyForContainer(CapsuleNotificationContainerView capsuleNotificationContainerView) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(System.identityHashCode(capsuleNotificationContainerView), CapsuleNotificationData.CAPSULE_NOTIF_KEY_PREFIX);
    }

    private final Drawable getAggregateIcon() {
        return (Drawable) this.aggregateIcon$delegate.getValue();
    }

    private final OplusContrastColorUtil getColorUtil() {
        return (OplusContrastColorUtil) this.colorUtil$delegate.getValue();
    }

    private final CapsuleNotificationContainerView getOrCreateCurrentContainer() {
        CapsuleNotificationContainerView capsuleNotificationContainerView = this.currentContainer;
        if (capsuleNotificationContainerView != null) {
            return capsuleNotificationContainerView;
        }
        CapsuleNotificationContainerView capsuleNotificationContainerViewCreateNewContainer = createNewContainer();
        setCurrentContainer(capsuleNotificationContainerViewCreateNewContainer);
        return capsuleNotificationContainerViewCreateNewContainer;
    }

    private final void setCurrentContainer(CapsuleNotificationContainerView capsuleNotificationContainerView) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("set currentContainer -> hash:", capsuleNotificationContainerView != null ? Integer.valueOf(System.identityHashCode(capsuleNotificationContainerView)) : "null", "CapsuleNotificationDataController-->", "SystemUi--Notification");
        }
        this.currentContainer = capsuleNotificationContainerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0352  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object buildAggregateNotificationData(java.util.List r20, int r21, com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.NotificationIconData r22, int r23, java.util.List r24, boolean r25, kotlin.coroutines.Continuation r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.buildAggregateNotificationData(java.util.List, int, com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$NotificationIconData, int, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0090, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008e -> B:30:0x0091). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object buildIconData(java.util.List r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$buildIconData$1 r0 = (com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$buildIconData$1 r0 = new com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$buildIconData$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L39
            java.lang.Object r8 = r0.L$2
            com.android.systemui.statusbar.notification.collection.PipelineEntry r8 = (com.android.systemui.statusbar.notification.collection.PipelineEntry) r8
            java.lang.Object r8 = r0.L$1
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L91
        L39:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3f:
            java.lang.Object r8 = r0.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L61
        L47:
            kotlin.ResultKt.throwOnFailure(r9)
            dagger.Lazy r9 = r7.mediaPlayerDataHelper
            java.lang.Object r9 = r9.get()
            com.oplus.systemui.notification.lockscreen.notification.CapsuleMediaPlayerDataHelper r9 = (com.oplus.systemui.notification.lockscreen.notification.CapsuleMediaPlayerDataHelper) r9
            if (r9 == 0) goto L66
            android.content.Context r2 = r7.context
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r9.getMediaNotificationIcon(r2, r0)
            if (r9 != r1) goto L61
            goto L90
        L61:
            com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$NotificationIconData r9 = (com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.NotificationIconData) r9
            if (r9 == 0) goto L66
            return r9
        L66:
            java.util.Iterator r9 = r8.iterator()
            r2 = r8
            r8 = r9
        L6c:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L96
            java.lang.Object r9 = r8.next()
            com.android.systemui.statusbar.notification.collection.PipelineEntry r9 = (com.android.systemui.statusbar.notification.collection.PipelineEntry) r9
            android.content.Context r5 = r7.context
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r6
            r0.L$1 = r8
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$2 = r6
            r0.label = r4
            java.lang.Object r9 = r7.getIconData(r9, r5, r0)
            if (r9 != r1) goto L91
        L90:
            return r1
        L91:
            com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$NotificationIconData r9 = (com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.NotificationIconData) r9
            if (r9 == 0) goto L6c
            return r9
        L96:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.buildIconData(java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final String buildMetricCapsuleContent(Context context, Notification notification) {
        Object objM10817constructorimpl;
        if (notification != null) {
            try {
                Notification.MetricStyle style = Notification.Builder.recoverBuilder(context, notification).getStyle();
                objM10817constructorimpl = Result.m10817constructorimpl(style instanceof Notification.MetricStyle ? style : null);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            Notification.MetricStyle metricStyle = (Notification.MetricStyle) objM10817constructorimpl;
            if (metricStyle != null) {
                Sequence sequenceExtractMetrics = MetricKt.extractMetrics(metricStyle, context);
                CapsuleNotificationDataController$$ExternalSyntheticLambda2 capsuleNotificationDataController$$ExternalSyntheticLambda2 = new CapsuleNotificationDataController$$ExternalSyntheticLambda2();
                capsuleNotificationDataController$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                String strJoinToString = SequencesKt___SequencesKt.joinToString(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.mapNotNull(sequenceExtractMetrics, capsuleNotificationDataController$$ExternalSyntheticLambda2), new CapsuleNotificationDataController$$ExternalSyntheticLambda3()), METRIC_CONTENT_SEPARATOR, (62 & 2) != 0 ? "" : null, (62 & 4) == 0 ? ")" : "", -1, "...", null);
                if (StringsKt__StringsKt.isBlank(strJoinToString)) {
                    return null;
                }
                return strJoinToString;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object buildSingleNotificationData(android.content.Context r29, com.android.systemui.statusbar.notification.collection.NotificationEntry r30, com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.NotificationIconData r31, java.util.List r32, kotlin.coroutines.jvm.internal.ContinuationImpl r33) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.buildSingleNotificationData(android.content.Context, com.android.systemui.statusbar.notification.collection.NotificationEntry, com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$NotificationIconData, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final int countDistinctSources(int i, List list) {
        StatusBarNotification sbn;
        String packageName;
        OplusNotificationEntryEx ex;
        CapsuleMediaPlayerDataHelper capsuleMediaPlayerDataHelper;
        List<String> mediaSourceKeys;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i > 0 && (capsuleMediaPlayerDataHelper = (CapsuleMediaPlayerDataHelper) this.mediaPlayerDataHelper.get()) != null && (mediaSourceKeys = capsuleMediaPlayerDataHelper.getMediaSourceKeys()) != null) {
            Iterator<T> it = mediaSourceKeys.iterator();
            while (it.hasNext()) {
                linkedHashSet.add((String) it.next());
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it2.next();
            boolean z = true;
            String strM = null;
            if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                NotificationEntry summary = groupEntry.getSummary();
                if (summary != null && (sbn = summary.getSbn()) != null && (packageName = sbn.getPackageName()) != null) {
                    NotificationEntry summary2 = groupEntry.getSummary();
                    if (!((summary2 == null || (ex = summary2.getEx()) == null) ? false : ((OplusNotificationEntryExImpl) ex).useAppIconForSmallIcon()) && AppInfoUtil.isSystemApk(this.context, packageName)) {
                        z = false;
                    }
                    boolean zIsMCSPkg = MCSUtil.isMCSPkg(sbn.getPackageName(), sbn.getOpPkg());
                    if (z || zIsMCSPkg || "com.oplus.olc".equals(packageName)) {
                        strM = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(sbn.getUserId(), packageName, "-");
                    } else {
                        strM = packageName + sbn.getUid() + sbn.getId();
                    }
                }
            } else if (pipelineEntry instanceof NotificationEntry) {
                NotificationEntry notificationEntry = (NotificationEntry) pipelineEntry;
                String packageName2 = notificationEntry.getSbn().getPackageName();
                OplusNotificationEntryEx ex2 = notificationEntry.getEx();
                if (!(ex2 != null ? ((OplusNotificationEntryExImpl) ex2).useAppIconForSmallIcon() : false) && AppInfoUtil.isSystemApk(this.context, packageName2)) {
                    z = false;
                }
                boolean zIsMCSPkg2 = MCSUtil.isMCSPkg(notificationEntry.getSbn());
                if (z || zIsMCSPkg2 || "com.oplus.olc".equals(packageName2)) {
                    strM = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(notificationEntry.getSbn().getUserId(), packageName2, "-");
                } else {
                    strM = packageName2 + notificationEntry.getSbn().getUid() + notificationEntry.getSbn().getId();
                }
            }
            if (strM != null) {
                linkedHashSet.add(strM);
            }
        }
        return linkedHashSet.size();
    }

    public final CapsuleNotificationContainerView createNewContainer() {
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, this.context, true, 4);
        contextUpdateDisplayConfiguration$default.getClass();
        return new CapsuleNotificationContainerView(contextUpdateDisplayConfiguration$default, this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("=== Capsule Refresh state ===");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isCapsuleState = ", isCapsuleState());
        CapsuleMediaPlayerDataHelper capsuleMediaPlayerDataHelper = (CapsuleMediaPlayerDataHelper) this.mediaPlayerDataHelper.get();
        printWriter.println("isShowMediaNotification()= " + (capsuleMediaPlayerDataHelper != null ? Boolean.valueOf(capsuleMediaPlayerDataHelper.isShowMediaNotification()) : null));
        printWriter.println("lastEntries.size= " + this.lastEntries.size());
        printWriter.println("=== Capsule data ===");
        CapsuleNotificationInnerData capsuleNotificationInnerData = this.lastAggregateData;
        if (capsuleNotificationInnerData == null) {
            printWriter.println("lastAggregateData = null");
            return;
        }
        printWriter.println("lastAggregateData.cardType = " + capsuleNotificationInnerData.getCardType());
        printWriter.println("lastAggregateData.notifCount = " + capsuleNotificationInnerData.getNotifCount());
        printWriter.println("lastAggregateData.mediaCount = " + capsuleNotificationInnerData.getMediaCount());
        printWriter.println("lastAggregateData.badgeCount = " + capsuleNotificationInnerData.getBadgeCount());
        NotificationIconData iconData = capsuleNotificationInnerData.getIconData();
        printWriter.println("lastAggregateData.iconKey = " + (iconData != null ? iconData.getKey() : null));
        NotificationIconData iconData2 = capsuleNotificationInnerData.getIconData();
        printWriter.println("lastAggregateData.iconPkg = " + (iconData2 != null ? iconData2.getPackageName() : null));
        NotificationIconData iconData3 = capsuleNotificationInnerData.getIconData();
        printWriter.println("lastAggregateData.isCloned = " + (iconData3 != null ? Boolean.valueOf(iconData3.isCloned) : null));
        NotificationIconData iconData4 = capsuleNotificationInnerData.getIconData();
        printWriter.println("lastAggregateData.isMediaPlayer = " + (iconData4 != null ? Boolean.valueOf(iconData4.isMediaPlayer) : null));
    }

    public final GroupIconManager getGroupIconManager() {
        return (GroupIconManager) this.iconManager.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r0v70, types: [T] */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r4v14, types: [int] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [T] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [T] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, android.graphics.drawable.Icon] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getIconData(com.android.systemui.statusbar.notification.collection.PipelineEntry r26, android.content.Context r27, kotlin.coroutines.jvm.internal.ContinuationImpl r28) {
        /*
            Method dump skipped, instructions count: 1378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.getIconData(com.android.systemui.statusbar.notification.collection.PipelineEntry, android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final NotificationActivityStarter getNotificationActivityStarter() {
        return (NotificationActivityStarter) this.notificationActivityStarter.get();
    }

    public final int getTextColor() {
        return this.textColor;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.systemui.statusbar.notification.collection.NotificationEntry getUpdatedNotificationEntry(java.util.List r9) {
        /*
            r8 = this;
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r9 = r9.iterator()
        Lb:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L41
            java.lang.Object r1 = r9.next()
            com.android.systemui.statusbar.notification.collection.PipelineEntry r1 = (com.android.systemui.statusbar.notification.collection.PipelineEntry) r1
            boolean r2 = r1 instanceof com.android.systemui.statusbar.notification.collection.NotificationEntry
            if (r2 == 0) goto L20
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsJVMKt.listOf(r1)
            goto L3b
        L20:
            boolean r2 = r1 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
            if (r2 == 0) goto L37
            com.android.systemui.statusbar.notification.collection.GroupEntry r1 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r1
            com.android.systemui.statusbar.notification.collection.NotificationEntry r1 = r1.getSummary()
            if (r1 == 0) goto L32
            java.util.List r1 = r1.getAttachedNotifChildren()
            if (r1 != 0) goto L3b
        L32:
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            goto L3b
        L37:
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        L3b:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            kotlin.collections.CollectionsKt__MutableCollectionsKt.addAll(r0, r1)
            goto Lb
        L41:
            java.util.List r9 = kotlin.collections.CollectionsKt___CollectionsKt.filterNotNull(r0)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            boolean r0 = r9.hasNext()
            r1 = 0
            if (r0 != 0) goto L54
            r0 = r1
            goto L81
        L54:
            java.lang.Object r0 = r9.next()
            boolean r2 = r9.hasNext()
            if (r2 != 0) goto L5f
            goto L81
        L5f:
            r2 = r0
            com.android.systemui.statusbar.notification.collection.NotificationEntry r2 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r2
            com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx r2 = r2.mNotificationEntryEx
            long r2 = r2.getUpdateTime()
        L68:
            java.lang.Object r4 = r9.next()
            r5 = r4
            com.android.systemui.statusbar.notification.collection.NotificationEntry r5 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r5
            com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx r5 = r5.mNotificationEntryEx
            long r5 = r5.getUpdateTime()
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 >= 0) goto L7b
            r0 = r4
            r2 = r5
        L7b:
            boolean r4 = r9.hasNext()
            if (r4 != 0) goto L68
        L81:
            com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r0
            if (r0 != 0) goto L87
        L85:
            r0 = r1
            goto Lc5
        L87:
            com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx r9 = r0.mNotificationEntryEx
            long r2 = r9.getUpdateTime()
            android.service.notification.StatusBarNotification r9 = r0.getSbn()
            android.app.Notification r9 = r9.getNotification()
            if (r9 != 0) goto L98
            goto L85
        L98:
            int r4 = r9.flags
            r4 = r4 & 2
            if (r4 == 0) goto La0
            r4 = 1
            goto La1
        La0:
            r4 = 0
        La1:
            java.lang.Class<android.app.Notification$MessagingStyle> r5 = android.app.Notification.MessagingStyle.class
            java.lang.Class r9 = r9.getNotificationStyle()
            boolean r9 = r5.equals(r9)
            java.util.Set<java.lang.String> r5 = com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.PACKAGES_ALLOW_NOTIF_UPDATE
            android.service.notification.StatusBarNotification r6 = r0.getSbn()
            java.lang.String r6 = r6.getPackageName()
            boolean r5 = r5.contains(r6)
            if (r4 != 0) goto L85
            if (r9 != 0) goto Lbf
            if (r5 == 0) goto L85
        Lbf:
            long r4 = r8.preLatestPostTime
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 <= 0) goto L85
        Lc5:
            if (r0 == 0) goto Ld0
            com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx r9 = r0.mNotificationEntryEx
            long r1 = r9.getUpdateTime()
            r8.preLatestPostTime = r1
            return r0
        Ld0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.getUpdatedNotificationEntry(java.util.List):com.android.systemui.statusbar.notification.collection.NotificationEntry");
    }

    public final void handleAggregateNotification(CapsuleNotificationInnerData capsuleNotificationInnerData, boolean z, Function1 function1, boolean z2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("show aggregate card , animate:", "CapsuleNotificationDataController-->", "SystemUi--Notification", z);
        }
        this.isNewNotificationPinned = false;
        CapsuleNotificationContainerView orCreateCurrentContainer = getOrCreateCurrentContainer();
        orCreateCurrentContainer.showAggregate(capsuleNotificationInnerData, z);
        String strGenerateKeyForContainer = generateKeyForContainer(orCreateCurrentContainer);
        this.key = strGenerateKeyForContainer;
        function1.invoke(new CapsuleNotificationData(strGenerateKeyForContainer, orCreateCurrentContainer, null, z2, 4));
    }

    public final boolean handleKeyguardSessionBoundary(Function1 function1) {
        if (this.hasExitKeyguard) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "CapsuleNotificationDataController-->exit keyguard, clear notification capsule hasExitKeyguard = false");
            }
            this.lastAggregateData = null;
            this.isNewNotificationPinned = false;
            setCurrentContainer(null);
            this.lastEntries = CollectionsKt__CollectionsKt.emptyList();
            this.pendingNewNotification = null;
            function1.invoke(null);
            this.hasExitKeyguard = false;
            return true;
        }
        KeyguardStateController keyguardStateController = (KeyguardStateController) this.keyguardStateController.get();
        if (keyguardStateController == null || !((KeyguardStateControllerImpl) keyguardStateController).mKeyguardGoingAway) {
            KeyguardStateController keyguardStateController2 = (KeyguardStateController) this.keyguardStateController.get();
            if (keyguardStateController2 != null && ((KeyguardStateControllerImpl) keyguardStateController2).mShowing) {
                return false;
            }
            LogBuffer logBuffer = DebugTool.INSTANCE.getLogBuffer();
            if (logBuffer != null) {
                logBuffer.log(TAG, LogLevel.DEBUG, "noNeedRefreshCapsuleData: not_keyguard", (Throwable) null);
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleNotificationDataController-->keyguard going away, skip refresh to keep encrypted state");
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleNewNotification(com.android.systemui.statusbar.notification.collection.NotificationEntry r12, com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.CapsuleNotificationInnerData r13, kotlin.jvm.functions.Function1 r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.handleNewNotification(com.android.systemui.statusbar.notification.collection.NotificationEntry, com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$CapsuleNotificationInnerData, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final boolean isCapsuleState() {
        return !((ILockScreenExtStateController) this.lockScreenExtStateController.get()).isStackState();
    }

    public final boolean noNeedRefreshCapsuleData(CapsuleNotificationInnerData capsuleNotificationInnerData, NotificationEntry notificationEntry) {
        CapsuleNotificationInnerData capsuleNotificationInnerData2 = this.lastAggregateData;
        if (capsuleNotificationInnerData2 != null) {
            if (capsuleNotificationInnerData2.getMediaCount() != capsuleNotificationInnerData.getMediaCount()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("mediaCount changed ", capsuleNotificationInnerData2.getMediaCount(), capsuleNotificationInnerData.getMediaCount(), " -> ", "CapsuleNotificationDataController-->"));
                    return false;
                }
            } else if (notificationEntry == null && capsuleNotificationInnerData2.hasSameContentAs(capsuleNotificationInnerData)) {
                if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    return true;
                }
                Log.d("SystemUi--Notification", "CapsuleNotificationDataController-->has same content, no need fresh");
                return true;
            }
        }
        return false;
    }

    public final void onConfigChanged() {
        CapsuleNotificationContainerView capsuleNotificationContainerView = this.currentContainer;
        if (capsuleNotificationContainerView != null) {
            capsuleNotificationContainerView.onConfigChanged();
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public void onEntryAdded(NotificationEntry notificationEntry) {
        KeyguardStateController keyguardStateController = (KeyguardStateController) this.keyguardStateController.get();
        if (keyguardStateController == null || !((KeyguardStateControllerImpl) keyguardStateController).mShowing) {
            return;
        }
        if (CapsuleNotificationUtils.isAutoSummary(notificationEntry)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onEntryAdded: skip auto group summary notification: ", notificationEntry.getKey(), "CapsuleNotificationDataController-->", "SystemUi--Notification");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onEntryAdded: ", notificationEntry.getKey(), "CapsuleNotificationDataController-->", "SystemUi--Notification");
        }
        this.pendingNewNotification = notificationEntry;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:(4:(1:(1:(11:15|213|16|17|161|162|165|(1:169)|193|194|195)(2:20|21))(14:22|206|23|24|25|210|114|(1:116)(1:120)|117|121|(1:123)(3:(2:137|(1:139)(1:140))(5:128|(4:130|(1:132)|133|136)(1:134)|135|133|136)|141|(3:143|144|145)(3:(1:152)(3:149|(1:151)|(2:155|(2:157|(1:218)(8:160|161|162|165|(2:167|169)|193|194|195))(8:163|164|162|165|(0)|193|194|195))(11:171|172|(1:178)(1:177)|179|(1:183)|184|(3:186|(1:190)|191)|192|193|194|195))|153|(0)(0)))|124|141|(0)(0)))(8:29|211|30|31|203|90|85|(5:92|(1:96)|99|100|101)(10:102|208|103|(1:105)(1:106)|107|108|204|109|110|(1:219)(11:113|25|210|114|(0)(0)|117|121|(0)(0)|124|141|(0)(0))))|28|200|201)(1:34))(4:35|(1:38)|37|159)|202|39|(3:41|42|43)(7:46|47|(1:51)|52|(1:54)(1:55)|56|(8:67|(4:70|(2:72|217)(2:73|216)|74|68)|215|75|(1:77)(1:78)|79|(1:81)(1:82)|(3:84|85|(0)(0))(4:86|(5:89|203|90|85|(0)(0))|37|159))(5:59|(1:63)|64|65|66))) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0141, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0142, code lost:
    
        r3 = r15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f5 A[Catch: all -> 0x02fc, TryCatch #5 {all -> 0x02fc, blocks: (B:114:0x02eb, B:116:0x02f5, B:121:0x0302, B:141:0x034f, B:143:0x0355, B:147:0x035e, B:149:0x0362, B:155:0x036f, B:157:0x0375, B:163:0x03be, B:172:0x0407, B:175:0x040f, B:179:0x0415, B:181:0x041b, B:183:0x0421, B:184:0x046d, B:186:0x0476, B:188:0x047c, B:190:0x0482, B:191:0x04a8, B:126:0x0310, B:128:0x0314, B:130:0x031b, B:132:0x0321, B:136:0x0333, B:139:0x0346, B:140:0x034b), top: B:210:0x02eb }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0355 A[Catch: all -> 0x02fc, TRY_LEAVE, TryCatch #5 {all -> 0x02fc, blocks: (B:114:0x02eb, B:116:0x02f5, B:121:0x0302, B:141:0x034f, B:143:0x0355, B:147:0x035e, B:149:0x0362, B:155:0x036f, B:157:0x0375, B:163:0x03be, B:172:0x0407, B:175:0x040f, B:179:0x0415, B:181:0x041b, B:183:0x0421, B:184:0x046d, B:186:0x0476, B:188:0x047c, B:190:0x0482, B:191:0x04a8, B:126:0x0310, B:128:0x0314, B:130:0x031b, B:132:0x0321, B:136:0x0333, B:139:0x0346, B:140:0x034b), top: B:210:0x02eb }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x036f A[Catch: all -> 0x02fc, TryCatch #5 {all -> 0x02fc, blocks: (B:114:0x02eb, B:116:0x02f5, B:121:0x0302, B:141:0x034f, B:143:0x0355, B:147:0x035e, B:149:0x0362, B:155:0x036f, B:157:0x0375, B:163:0x03be, B:172:0x0407, B:175:0x040f, B:179:0x0415, B:181:0x041b, B:183:0x0421, B:184:0x046d, B:186:0x0476, B:188:0x047c, B:190:0x0482, B:191:0x04a8, B:126:0x0310, B:128:0x0314, B:130:0x031b, B:132:0x0321, B:136:0x0333, B:139:0x0346, B:140:0x034b), top: B:210:0x02eb }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03cc A[Catch: all -> 0x0282, TryCatch #1 {all -> 0x0282, blocks: (B:165:0x03c4, B:167:0x03cc, B:169:0x03d2, B:193:0x04ac, B:90:0x0234, B:92:0x0243, B:94:0x0255, B:96:0x025b, B:99:0x0285), top: B:203:0x0234 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0243 A[Catch: all -> 0x0282, TryCatch #1 {all -> 0x0282, blocks: (B:165:0x03c4, B:167:0x03cc, B:169:0x03d2, B:193:0x04ac, B:90:0x0234, B:92:0x0243, B:94:0x0255, B:96:0x025b, B:99:0x0285), top: B:203:0x0234 }] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshCapsuleData(java.util.List<? extends com.android.systemui.statusbar.notification.collection.PipelineEntry> r30, com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.RefreshReason r31, kotlin.jvm.functions.Function1 r32, kotlin.coroutines.Continuation r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.refreshCapsuleData(java.util.List, com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$RefreshReason, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object refreshCapsuleDataByMedia(Function1 function1, Continuation continuation) throws Throwable {
        Object objRefreshCapsuleData = refreshCapsuleData(this.lastEntries, RefreshReason.MEDIA_CHANGE, function1, continuation);
        return objRefreshCapsuleData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefreshCapsuleData : Unit.INSTANCE;
    }

    public final void registerSystemStateListeners() {
        if (this.isSystemStateListenersRegistered) {
            return;
        }
        this.isSystemStateListenersRegistered = true;
        BuildersKt.launch$default(this.mainScope, Dispatchers.getMain().getImmediate(), null, new C21231(null), 2);
        ConfigurationController configurationController = (ConfigurationController) this.configurationController.get();
        if (configurationController != null) {
            configurationController.addCallback(this.configurationCallback);
        }
        DumpManager dumpManager = (DumpManager) this.dumpManager.get();
        if (dumpManager != null) {
            dumpManager.registerDumpable(this);
        }
        NotifPipeline notifPipeline = (NotifPipeline) this.pipeline.get();
        if (notifPipeline != null) {
            notifPipeline.addCollectionListener(this);
        }
        KeyguardStateController keyguardStateController = (KeyguardStateController) this.keyguardStateController.get();
        if (keyguardStateController != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            ((KeyguardStateControllerImpl) keyguardStateController).addCallback((KeyguardStateController.Callback) anonymousClass2);
        }
    }

    public final void showAggregate(boolean z) {
        this.isNewNotificationPinned = false;
        CapsuleNotificationInnerData capsuleNotificationInnerData = this.lastAggregateData;
        if (capsuleNotificationInnerData != null) {
            getOrCreateCurrentContainer().showAggregate(capsuleNotificationInnerData, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotificationIconData {
        private final NotificationEntry entry;
        private final Drawable icon;
        private final Integer iconColor;
        public final boolean isCloned;
        public final boolean isMediaPlayer;
        private final String key;
        private final String packageName;
        private final Icon smallIcon;

        public /* synthetic */ NotificationIconData(String str, String str2, Drawable drawable, Icon icon, boolean z, Integer num, NotificationEntry notificationEntry, int i) {
            this(str, str2, drawable, icon, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : num, notificationEntry, false);
        }

        public final String component1() {
            return this.key;
        }

        public final String component2() {
            return this.packageName;
        }

        public final Drawable component3() {
            return this.icon;
        }

        public final Icon component4() {
            return this.smallIcon;
        }

        public final Integer component6() {
            return this.iconColor;
        }

        public final NotificationEntry component7() {
            return this.entry;
        }

        public final NotificationIconData copy(String str, String str2, Drawable drawable, Icon icon, boolean z, Integer num, NotificationEntry notificationEntry, boolean z2) {
            return new NotificationIconData(str, str2, drawable, icon, z, num, notificationEntry, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NotificationIconData)) {
                return false;
            }
            NotificationIconData notificationIconData = (NotificationIconData) obj;
            return Intrinsics.areEqual(this.key, notificationIconData.key) && Intrinsics.areEqual(this.packageName, notificationIconData.packageName) && Intrinsics.areEqual(this.icon, notificationIconData.icon) && Intrinsics.areEqual(this.smallIcon, notificationIconData.smallIcon) && this.isCloned == notificationIconData.isCloned && Intrinsics.areEqual(this.iconColor, notificationIconData.iconColor) && Intrinsics.areEqual(this.entry, notificationIconData.entry) && this.isMediaPlayer == notificationIconData.isMediaPlayer;
        }

        public final NotificationEntry getEntry() {
            return this.entry;
        }

        public final Drawable getIcon() {
            return this.icon;
        }

        public final Integer getIconColor() {
            return this.iconColor;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final Icon getSmallIcon() {
            return this.smallIcon;
        }

        public final int hashCode() {
            int iHashCode = this.key.hashCode() * 31;
            String str = this.packageName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Drawable drawable = this.icon;
            int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
            Icon icon = this.smallIcon;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (icon == null ? 0 : icon.hashCode())) * 31, 31, this.isCloned);
            Integer num = this.iconColor;
            int iHashCode4 = (iM + (num == null ? 0 : num.hashCode())) * 31;
            NotificationEntry notificationEntry = this.entry;
            return Boolean.hashCode(this.isMediaPlayer) + ((iHashCode4 + (notificationEntry != null ? notificationEntry.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.key;
            String str2 = this.packageName;
            Drawable drawable = this.icon;
            Icon icon = this.smallIcon;
            Integer num = this.iconColor;
            NotificationEntry notificationEntry = this.entry;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("NotificationIconData(key=", str, ", packageName=", str2, ", icon=");
            sbM.append(drawable);
            sbM.append(", smallIcon=");
            sbM.append(icon);
            sbM.append(", isCloned=");
            sbM.append(this.isCloned);
            sbM.append(", iconColor=");
            sbM.append(num);
            sbM.append(", entry=");
            sbM.append(notificationEntry);
            sbM.append(", isMediaPlayer=");
            sbM.append(this.isMediaPlayer);
            sbM.append(")");
            return sbM.toString();
        }

        public NotificationIconData(String str, String str2, Drawable drawable, Icon icon, boolean z, Integer num, NotificationEntry notificationEntry, boolean z2) {
            this.key = str;
            this.packageName = str2;
            this.icon = drawable;
            this.smallIcon = icon;
            this.isCloned = z;
            this.iconColor = num;
            this.entry = notificationEntry;
            this.isMediaPlayer = z2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CapsuleNotificationInnerData {
        private final Drawable avatarIcon;
        private final Integer badgeCount;
        private final CardType cardType;
        private final String content;
        private final Integer iconColor;
        private final NotificationIconData iconData;
        public final int mediaCount;
        public final int notifCount;
        private final List<CapsuleNotificationReportData> reportDataList;
        private final String title;

        public /* synthetic */ CapsuleNotificationInnerData(NotificationIconData notificationIconData, String str, String str2, CardType cardType, Integer num, Drawable drawable, Integer num2, int i, int i2, List list, int i3) {
            this(notificationIconData, str, str2, cardType, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? null : drawable, (i3 & 64) != 0 ? null : num2, (i3 & 128) != 0 ? 1 : i, (i3 & 256) != 0 ? 0 : i2, list);
        }

        public final NotificationIconData component1() {
            return this.iconData;
        }

        public final List<CapsuleNotificationReportData> component10() {
            return this.reportDataList;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.content;
        }

        public final CardType component4() {
            return this.cardType;
        }

        public final Integer component5() {
            return this.badgeCount;
        }

        public final Drawable component6() {
            return this.avatarIcon;
        }

        public final Integer component7() {
            return this.iconColor;
        }

        public final CapsuleNotificationInnerData copy(NotificationIconData notificationIconData, String str, String str2, CardType cardType, Integer num, Drawable drawable, Integer num2, int i, int i2, List<CapsuleNotificationReportData> list) {
            return new CapsuleNotificationInnerData(notificationIconData, str, str2, cardType, num, drawable, num2, i, i2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CapsuleNotificationInnerData)) {
                return false;
            }
            CapsuleNotificationInnerData capsuleNotificationInnerData = (CapsuleNotificationInnerData) obj;
            return Intrinsics.areEqual(this.iconData, capsuleNotificationInnerData.iconData) && Intrinsics.areEqual(this.title, capsuleNotificationInnerData.title) && Intrinsics.areEqual(this.content, capsuleNotificationInnerData.content) && this.cardType == capsuleNotificationInnerData.cardType && Intrinsics.areEqual(this.badgeCount, capsuleNotificationInnerData.badgeCount) && Intrinsics.areEqual(this.avatarIcon, capsuleNotificationInnerData.avatarIcon) && Intrinsics.areEqual(this.iconColor, capsuleNotificationInnerData.iconColor) && this.notifCount == capsuleNotificationInnerData.notifCount && this.mediaCount == capsuleNotificationInnerData.mediaCount && Intrinsics.areEqual(this.reportDataList, capsuleNotificationInnerData.reportDataList);
        }

        public final Drawable getAvatarIcon() {
            return this.avatarIcon;
        }

        public final Integer getBadgeCount() {
            return this.badgeCount;
        }

        public final CardType getCardType() {
            return this.cardType;
        }

        public final String getContent() {
            return this.content;
        }

        public final Integer getIconColor() {
            return this.iconColor;
        }

        public final NotificationIconData getIconData() {
            return this.iconData;
        }

        public final int getMediaCount() {
            return this.mediaCount;
        }

        public final int getNotifCount() {
            return this.notifCount;
        }

        public final List<CapsuleNotificationReportData> getReportDataList() {
            return this.reportDataList;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean hasSameContentAs(CapsuleNotificationInnerData capsuleNotificationInnerData) {
            return Intrinsics.areEqual(this.title, capsuleNotificationInnerData.title) && Intrinsics.areEqual(this.content, capsuleNotificationInnerData.content) && hasSameStructAs(capsuleNotificationInnerData);
        }

        public final boolean hasSameStructAs(CapsuleNotificationInnerData capsuleNotificationInnerData) {
            NotificationIconData notificationIconData = this.iconData;
            String key = notificationIconData != null ? notificationIconData.getKey() : null;
            NotificationIconData notificationIconData2 = capsuleNotificationInnerData.iconData;
            return Intrinsics.areEqual(key, notificationIconData2 != null ? notificationIconData2.getKey() : null) && this.notifCount == capsuleNotificationInnerData.notifCount && this.mediaCount == capsuleNotificationInnerData.mediaCount;
        }

        public final int hashCode() {
            NotificationIconData notificationIconData = this.iconData;
            int iHashCode = (this.cardType.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((notificationIconData == null ? 0 : notificationIconData.hashCode()) * 31, 31, this.title), 31, this.content)) * 31;
            Integer num = this.badgeCount;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Drawable drawable = this.avatarIcon;
            int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
            Integer num2 = this.iconColor;
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.mediaCount, MonoSpline$$ExternalSyntheticOutline0.m(this.notifCount, (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31, 31), 31);
            List<CapsuleNotificationReportData> list = this.reportDataList;
            return iM + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "CapsuleNotificationInnerData(iconData=" + this.iconData + ", title=" + this.title + ", content=" + this.content + ", cardType=" + this.cardType + ", badgeCount=" + this.badgeCount + ", avatarIcon=" + this.avatarIcon + ", iconColor=" + this.iconColor + ", notifCount=" + this.notifCount + ", mediaCount=" + this.mediaCount + ", reportDataList=" + this.reportDataList + ")";
        }

        public CapsuleNotificationInnerData(NotificationIconData notificationIconData, String str, String str2, CardType cardType, Integer num, Drawable drawable, Integer num2, int i, int i2, List<CapsuleNotificationReportData> list) {
            this.iconData = notificationIconData;
            this.title = str;
            this.content = str2;
            this.cardType = cardType;
            this.badgeCount = num;
            this.avatarIcon = drawable;
            this.iconColor = num2;
            this.notifCount = i;
            this.mediaCount = i2;
            this.reportDataList = list;
        }
    }
}
