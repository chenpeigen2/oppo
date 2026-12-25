package com.oplusos.systemui.notification.commercialize;

import android.content.Context;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.CommonUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.commercialize.CommercializeSettingsValueProxy;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CommercialBlackListManager implements UserTracker.Callback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CommercialBlackListManager";
    private static final String UPDATE_REASON_BLACK_LIST_CHANGED = "mSuperPowerSaveSettingsObserver Changed";
    private static final String USER_BLACK_LIST = "notification_commercial_black_list";
    private static CommercialBlackListManager instance;
    private Function1 isAllowCommercialBlackListManager;
    public volatile boolean isRegister;
    private WeakReference<Context> weakCtx;
    private final CopyOnWriteArraySet<String> blackListSet = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArraySet<String> exemptionSet = new CopyOnWriteArraySet<>();
    public final UserTracker userTracker = (UserTracker) Dependency.sDependency.getDependencyInner(UserTracker.class);
    public int currentUserId = UserHandle.myUserId();
    public final Executor mainExecutor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.MAIN_EXECUTOR);
    private final AbstractObserver notificationBlackListAppObserver = new CommercializeSettingsValueProxy.NotificationBlackListAppObserver() { // from class: com.oplusos.systemui.notification.commercialize.CommercialBlackListManager$notificationBlackListAppObserver$1
        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            Context context = getContext();
            if (context != null) {
                CommercialBlackListManager commercialBlackListManager = this.this$0;
                if (commercialBlackListManager.updateBlackList(context)) {
                    commercialBlackListManager.mainExecutor.execute(CommercialBlackListManager$updateNotificationUI$1.INSTANCE);
                }
            } else {
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "CommercialBlackListManager", "blacklist init fail", null, 8);
            }
            CommercialBlackListManager commercialBlackListManager2 = this.this$0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "CommercialBlackListManager-->".concat("change: " + z + ", update blacklist:" + commercialBlackListManager2.blackListSet));
            }
        }
    };
    private final AbstractObserver exemptionListAppObserver = new CommercializeSettingsValueProxy.UnimportantExemptionObserver() { // from class: com.oplusos.systemui.notification.commercialize.CommercialBlackListManager$exemptionListAppObserver$1
        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            Context context = getContext();
            if (context != null) {
                CommercialBlackListManager commercialBlackListManager = this.this$0;
                if (CommercialBlackListManager.access$updateUnimportantExemptionList(commercialBlackListManager, context)) {
                    commercialBlackListManager.mainExecutor.execute(CommercialBlackListManager$updateNotificationUI$1.INSTANCE);
                }
            } else {
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "CommercialBlackListManager", "unimportant exemption list change fail", null, 8);
            }
            CommercialBlackListManager commercialBlackListManager2 = this.this$0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "CommercialBlackListManager-->".concat("change: " + z + ", update exemption list:" + commercialBlackListManager2.exemptionSet));
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.util.Set getUnimportantExemptionListFromSettings(android.content.Context r5) {
            /*
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
                r0.<init>()
                com.oplusos.systemui.notification.commercialize.CommercializeSettingsValueProxy$Companion r1 = com.oplusos.systemui.notification.commercialize.CommercializeSettingsValueProxy.Companion
                java.lang.String r5 = r1.getUnimportantExemptionString(r5)
                if (r5 == 0) goto L66
                kotlin.text.Regex r1 = new kotlin.text.Regex
                java.lang.String r2 = ","
                r1.<init>(r2)
                r2 = 0
                java.util.List r5 = r1.split(r5, r2)
                boolean r1 = r5.isEmpty()
                if (r1 != 0) goto L47
                int r1 = r5.size()
                java.util.ListIterator r1 = r5.listIterator(r1)
            L27:
                boolean r3 = r1.hasPrevious()
                if (r3 == 0) goto L47
                java.lang.Object r3 = r1.previous()
                java.lang.String r3 = (java.lang.String) r3
                int r3 = r3.length()
                if (r3 != 0) goto L3a
                goto L27
            L3a:
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                int r1 = r1.nextIndex()
                int r1 = r1 + 1
                java.util.List r5 = kotlin.collections.CollectionsKt___CollectionsKt.take(r5, r1)
                goto L4b
            L47:
                java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            L4b:
                java.util.Collection r5 = (java.util.Collection) r5
                java.lang.String[] r1 = new java.lang.String[r2]
                java.lang.Object[] r5 = r5.toArray(r1)
                java.lang.String[] r5 = (java.lang.String[]) r5
                int r1 = r5.length
            L56:
                if (r2 >= r1) goto L66
                r3 = r5[r2]
                int r4 = r3.length()
                if (r4 <= 0) goto L63
                r0.add(r3)
            L63:
                int r2 = r2 + 1
                goto L56
            L66:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.notification.commercialize.CommercialBlackListManager.Companion.getUnimportantExemptionListFromSettings(android.content.Context):java.util.Set");
        }

        public final void addExemption(String str, Context context) {
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(getUnimportantExemptionListFromSettings(context));
            if (!mutableSet.contains(str)) {
                mutableSet.add(str);
            }
            CommercializeSettingsValueProxy.Companion.putUnimportantExemptionString(context, CollectionsKt___CollectionsKt.joinToString$default(mutableSet, ",", null, null, null, 62));
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("add exemption ", str, "CommercialBlackListManager-->", "SystemUi--Notification");
            }
        }

        public final CommercialBlackListManager getInstance(Context context) {
            if (CommercialBlackListManager.instance == null) {
                synchronized (CommercialBlackListManager.class) {
                    if (CommercialBlackListManager.instance == null) {
                        CommercialBlackListManager.instance = new CommercialBlackListManager();
                        CommercialBlackListManager commercialBlackListManager = CommercialBlackListManager.instance;
                        if (commercialBlackListManager != null) {
                            commercialBlackListManager.registerObserver(context);
                        }
                    }
                }
            }
            CommercialBlackListManager commercialBlackListManager2 = CommercialBlackListManager.instance;
            commercialBlackListManager2.getClass();
            return commercialBlackListManager2;
        }
    }

    public static final boolean access$updateUnimportantExemptionList(CommercialBlackListManager commercialBlackListManager, Context context) {
        commercialBlackListManager.getClass();
        Companion.getClass();
        Set unimportantExemptionListFromSettings = Companion.getUnimportantExemptionListFromSettings(context);
        boolean zIsDiffContent = CommonUtils.isDiffContent(commercialBlackListManager.exemptionSet, unimportantExemptionListFromSettings);
        commercialBlackListManager.exemptionSet.clear();
        commercialBlackListManager.exemptionSet.addAll(unimportantExemptionListFromSettings);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CommercialBlackListManager-->".concat("update UnimportantExemptionList:" + commercialBlackListManager.exemptionSet));
        }
        return zIsDiffContent;
    }

    public static final void addExemption(String str, Context context) {
        Companion.addExemption(str, context);
    }

    public static final CommercialBlackListManager getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final Function1 isAllowCommercialBlackListManager() {
        return this.isAllowCommercialBlackListManager;
    }

    public final boolean isInBlackList(StatusBarNotification statusBarNotification) {
        if (statusBarNotification != null && this.currentUserId == 0 && this.blackListSet.contains(statusBarNotification.getPackageName()) && !this.exemptionSet.contains(statusBarNotification.getPackageName())) {
            Function1 function1 = this.isAllowCommercialBlackListManager;
            if (function1 != null ? ((Boolean) function1.invoke(statusBarNotification)).booleanValue() : true) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public void onUserChanged(int i, Context context) {
        super.onUserChanged(i, context);
        this.currentUserId = i;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "user change ", "CommercialBlackListManager-->", "SystemUi--Notification");
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    public final void registerObserver(Context context) {
        if (this.isRegister) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CommercialBlackListManager-->black list register");
        }
        this.isRegister = true;
        this.weakCtx = new WeakReference<>(context.getApplicationContext());
        this.exemptionSet.clear();
        CopyOnWriteArraySet<String> copyOnWriteArraySet = this.exemptionSet;
        Companion.getClass();
        copyOnWriteArraySet.addAll(Companion.getUnimportantExemptionListFromSettings(context));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CommercialBlackListManager-->".concat("init UnimportantExemptionList:" + this.exemptionSet));
        }
        this.blackListSet.clear();
        updateBlackList(context);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CommercialBlackListManager-->".concat("init blacklist:" + this.blackListSet));
        }
        this.notificationBlackListAppObserver.registerForUserSwitch(context.getApplicationContext(), true);
        this.exemptionListAppObserver.registerForUserSwitch(context.getApplicationContext(), true);
        this.userTracker.addCallback(this, this.mainExecutor);
    }

    public final void setAllowCommercialBlackListManager(Function1 function1) {
        this.isAllowCommercialBlackListManager = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateBlackList(android.content.Context r6) {
        /*
            r5 = this;
            com.oplusos.systemui.notification.commercialize.CommercializeSettingsValueProxy$Companion r0 = com.oplusos.systemui.notification.commercialize.CommercializeSettingsValueProxy.Companion
            java.lang.String r6 = r0.getBlackListString(r6)
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            if (r6 == 0) goto L66
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r2 = ","
            r1.<init>(r2)
            r2 = 0
            java.util.List r6 = r1.split(r6, r2)
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L47
            int r1 = r6.size()
            java.util.ListIterator r1 = r6.listIterator(r1)
        L27:
            boolean r3 = r1.hasPrevious()
            if (r3 == 0) goto L47
            java.lang.Object r3 = r1.previous()
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.length()
            if (r3 != 0) goto L3a
            goto L27
        L3a:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            int r1 = r1.nextIndex()
            int r1 = r1 + 1
            java.util.List r6 = kotlin.collections.CollectionsKt___CollectionsKt.take(r6, r1)
            goto L4b
        L47:
            java.util.List r6 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        L4b:
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.String[] r1 = new java.lang.String[r2]
            java.lang.Object[] r6 = r6.toArray(r1)
            java.lang.String[] r6 = (java.lang.String[]) r6
            int r1 = r6.length
        L56:
            if (r2 >= r1) goto L66
            r3 = r6[r2]
            int r4 = r3.length()
            if (r4 <= 0) goto L63
            r0.add(r3)
        L63:
            int r2 = r2 + 1
            goto L56
        L66:
            java.util.concurrent.CopyOnWriteArraySet<java.lang.String> r6 = r5.blackListSet
            boolean r6 = com.oplusos.systemui.common.util.CommonUtils.isDiffContent(r6, r0)
            java.util.concurrent.CopyOnWriteArraySet<java.lang.String> r1 = r5.blackListSet
            r1.clear()
            java.util.concurrent.CopyOnWriteArraySet<java.lang.String> r5 = r5.blackListSet
            r5.addAll(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.notification.commercialize.CommercialBlackListManager.updateBlackList(android.content.Context):boolean");
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
