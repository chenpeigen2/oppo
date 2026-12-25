package com.android.systemui.tuner;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.UserInfo;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.SystemClock;
import android.os.UserManager;
import android.provider.Settings;
import android.util.ArrayMap;
import android.util.ArraySet;
import com.android.internal.util.ArrayUtils;
import com.android.systemui.DejankUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.leak.LeakDetector;
import com.android.systemui.util.leak.TrackedCollections;
import com.android.systemui.util.leak.WeakIdentityHashMap;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.Reference;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class TunerServiceImpl extends TunerService {
    public static final String[] RESET_EXCEPTION_LIST = {QsSettingsValueProxy.KEY_TILES_SETTING, "doze_always_on", "qs_media_resumption", ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY};
    public final ContentResolver mContentResolver;
    public final Context mContext;
    public int mCurrentUser;
    public UserTracker.Callback mCurrentUserTracker;
    public final DemoModeController mDemoModeController;
    public final LeakDetector mLeakDetector;
    public final ArrayMap mListeningUris;
    public final Observer mObserver;
    public final Lazy mSystemUIDialogFactoryLazy;
    public final ConcurrentHashMap mTunableLookup;
    public final HashSet mTunables;
    public final ComponentName mTunerComponent;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Observer extends ContentObserver {
        public Observer() {
            super(new Handler(Looper.getMainLooper()));
        }

        public final void onChange(boolean z, Collection collection, int i, int i2) {
            if (i2 == TunerServiceImpl.this.mUserTracker.getUserId()) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Uri uri = (Uri) it.next();
                    TunerServiceImpl tunerServiceImpl = TunerServiceImpl.this;
                    String str = (String) tunerServiceImpl.mListeningUris.get(uri);
                    Set set = (Set) tunerServiceImpl.mTunableLookup.get(str);
                    if (set != null) {
                        String stringForUser = Settings.Secure.getStringForUser(tunerServiceImpl.mContentResolver, str, tunerServiceImpl.mCurrentUser);
                        if (QsSettingsValueProxy.KEY_TILES_SETTING.equals(str)) {
                            if (((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getOplusQsBackUpEx().replaceQsTileToNew(tunerServiceImpl.mCurrentUser, stringForUser)) {
                                stringForUser = Settings.Secure.getStringForUser(tunerServiceImpl.mContentResolver, str, tunerServiceImpl.mCurrentUser);
                            }
                            LogUtil.i("TunerService", "reloadSetting, mCurrentUser = " + tunerServiceImpl.mCurrentUser + ", value = " + stringForUser);
                        }
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            ((TunerService.Tunable) it2.next()).onTuningChanged(str, stringForUser);
                        }
                    }
                }
            }
        }
    }

    public TunerServiceImpl(Context context, Handler handler, LeakDetector leakDetector, DemoModeController demoModeController, UserTracker userTracker, Lazy lazy) {
        super(context);
        this.mObserver = new Observer();
        this.mListeningUris = new ArrayMap();
        this.mTunableLookup = new ConcurrentHashMap();
        this.mTunables = LeakDetector.ENABLED ? new HashSet() : null;
        this.mContext = context;
        this.mSystemUIDialogFactoryLazy = lazy;
        this.mContentResolver = context.getContentResolver();
        this.mLeakDetector = leakDetector;
        this.mDemoModeController = demoModeController;
        this.mUserTracker = userTracker;
        this.mTunerComponent = new ComponentName(context, (Class<?>) TunerActivity.class);
        Iterator it = UserManager.get(context).getUsers().iterator();
        while (it.hasNext()) {
            this.mCurrentUser = ((UserInfo) it.next()).getUserHandle().getIdentifier();
            if (getValue(0, "sysui_tuner_version") != 4) {
                int value = getValue(0, "sysui_tuner_version");
                if (value < 2) {
                    setTunerEnabled(false);
                }
                if (value < 4) {
                    int i = this.mCurrentUser;
                    TunerServiceImpl$$ExternalSyntheticLambda1 tunerServiceImpl$$ExternalSyntheticLambda1 = new TunerServiceImpl$$ExternalSyntheticLambda1();
                    tunerServiceImpl$$ExternalSyntheticLambda1.f$0 = this;
                    tunerServiceImpl$$ExternalSyntheticLambda1.f$1 = i;
                    VarHandle.storeStoreFence();
                    handler.postDelayed(tunerServiceImpl$$ExternalSyntheticLambda1, 5000L);
                }
                setValue(4, "sysui_tuner_version");
            }
        }
        this.mCurrentUser = this.mUserTracker.getUserId();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCurrentUserTracker = anonymousClass1;
        this.mUserTracker.addCallback(anonymousClass1, new HandlerExecutor(handler));
    }

    @Override // com.android.systemui.tuner.TunerService
    public final void addTunable(TunerService.Tunable tunable, String... strArr) {
        for (String str : strArr) {
            if (!this.mTunableLookup.containsKey(str)) {
                this.mTunableLookup.put(str, new ArraySet());
            }
            ((Set) this.mTunableLookup.get(str)).add(tunable);
            if (LeakDetector.ENABLED) {
                this.mTunables.add(tunable);
                LeakDetector leakDetector = this.mLeakDetector;
                HashSet hashSet = this.mTunables;
                TrackedCollections trackedCollections = leakDetector.mTrackedCollections;
                if (trackedCollections != null) {
                    synchronized (trackedCollections) {
                        try {
                            WeakIdentityHashMap weakIdentityHashMap = trackedCollections.mCollections;
                            while (true) {
                                Reference referencePoll = weakIdentityHashMap.mRefQueue.poll();
                                if (referencePoll == null) {
                                    break;
                                } else {
                                    weakIdentityHashMap.mMap.remove(referencePoll);
                                }
                            }
                            HashMap map = weakIdentityHashMap.mMap;
                            WeakIdentityHashMap.CmpWeakReference cmpWeakReference = new WeakIdentityHashMap.CmpWeakReference(hashSet);
                            cmpWeakReference.mHashCode = System.identityHashCode(hashSet);
                            VarHandle.storeStoreFence();
                            TrackedCollections.CollectionState collectionState = (TrackedCollections.CollectionState) map.get(cmpWeakReference);
                            if (collectionState == null) {
                                collectionState = new TrackedCollections.CollectionState();
                                collectionState.halfwayCount = -1;
                                collectionState.lastCount = -1;
                                collectionState.startUptime = SystemClock.uptimeMillis();
                                WeakIdentityHashMap weakIdentityHashMap2 = trackedCollections.mCollections;
                                while (true) {
                                    Reference referencePoll2 = weakIdentityHashMap2.mRefQueue.poll();
                                    if (referencePoll2 == null) {
                                        break;
                                    } else {
                                        weakIdentityHashMap2.mMap.remove(referencePoll2);
                                    }
                                }
                                HashMap map2 = weakIdentityHashMap2.mMap;
                                WeakIdentityHashMap.CmpWeakReference cmpWeakReference2 = new WeakIdentityHashMap.CmpWeakReference(hashSet, weakIdentityHashMap2.mRefQueue);
                                cmpWeakReference2.mHashCode = System.identityHashCode(hashSet);
                                VarHandle.storeStoreFence();
                                map2.put(cmpWeakReference2, collectionState);
                            }
                            if (collectionState.halfwayCount == -1 && SystemClock.uptimeMillis() - collectionState.startUptime > 1800000) {
                                collectionState.halfwayCount = collectionState.lastCount;
                            }
                            collectionState.lastCount = hashSet.size();
                            SystemClock.uptimeMillis();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            Uri uriFor = Settings.Secure.getUriFor(str);
            if (!this.mListeningUris.containsKey(uriFor)) {
                this.mListeningUris.put(uriFor, str);
                this.mContentResolver.registerContentObserver(uriFor, false, this.mObserver, this.mCurrentUser);
            }
            TunerServiceImpl$$ExternalSyntheticLambda0 tunerServiceImpl$$ExternalSyntheticLambda0 = new TunerServiceImpl$$ExternalSyntheticLambda0();
            tunerServiceImpl$$ExternalSyntheticLambda0.f$0 = this;
            tunerServiceImpl$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            tunable.onTuningChanged(str, (String) DejankUtils.whitelistIpcs(tunerServiceImpl$$ExternalSyntheticLambda0));
        }
    }

    @Override // com.android.systemui.tuner.TunerService
    public final void clearAll() {
        clearAllFromUser(this.mCurrentUser);
    }

    public final void clearAllFromUser(int i) {
        DemoModeController demoModeController = this.mDemoModeController;
        demoModeController.setGlobal(0, DemoModeController.DEMO_MODE_ON);
        demoModeController.setGlobal(0, DemoModeController.DEMO_MODE_ALLOWED);
        for (String str : this.mTunableLookup.keySet()) {
            if (!ArrayUtils.contains(RESET_EXCEPTION_LIST, str)) {
                Settings.Secure.putStringForUser(this.mContentResolver, str, null, i);
            }
        }
    }

    @Override // com.android.systemui.tuner.TunerService
    public int getCurrentUserId() {
        return this.mCurrentUser;
    }

    @Override // com.android.systemui.tuner.TunerService
    public final int getValue(int i, String str) {
        return Settings.Secure.getIntForUser(this.mContentResolver, str, i, this.mCurrentUser);
    }

    @Override // com.android.systemui.tuner.TunerService
    public final void removeTunable(TunerService.Tunable tunable) {
        Iterator it = this.mTunableLookup.values().iterator();
        while (it.hasNext()) {
            ((Set) it.next()).remove(tunable);
        }
        if (LeakDetector.ENABLED) {
            this.mTunables.remove(tunable);
        }
    }

    @Override // com.android.systemui.tuner.TunerService
    public void setTunerEnabled(boolean z) {
        this.mUserTracker.getUserContext().getPackageManager().setComponentEnabledSetting(this.mTunerComponent, z ? 1 : 2, 1);
    }

    @Override // com.android.systemui.tuner.TunerService
    public final void setValue(String str, String str2) {
        Settings.Secure.putStringForUser(this.mContentResolver, str, str2, this.mCurrentUser);
    }

    @Override // com.android.systemui.tuner.TunerService
    public final void showResetRequest(TunerFragment$$ExternalSyntheticLambda0 tunerFragment$$ExternalSyntheticLambda0) {
        SystemUIDialog systemUIDialogCreate = ((SystemUIDialog.Factory) this.mSystemUIDialogFactoryLazy.get()).create();
        systemUIDialogCreate.setShowForAllUsers(true);
        systemUIDialogCreate.setMessage(R.string.remove_from_settings_prompt);
        systemUIDialogCreate.setButton(-2, this.mContext.getString(R.string.cancel), (DialogInterface.OnClickListener) null);
        String string = this.mContext.getString(R.string.tuner_remove);
        TunerServiceImpl$$ExternalSyntheticLambda2 tunerServiceImpl$$ExternalSyntheticLambda2 = new TunerServiceImpl$$ExternalSyntheticLambda2();
        tunerServiceImpl$$ExternalSyntheticLambda2.f$0 = this;
        tunerServiceImpl$$ExternalSyntheticLambda2.f$1 = tunerFragment$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        systemUIDialogCreate.setButton(-1, string, tunerServiceImpl$$ExternalSyntheticLambda2);
        systemUIDialogCreate.show();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.tuner.TunerServiceImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ TunerServiceImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            StringBuilder sb = new StringBuilder(" onUserChanged, mCurrentUser= ");
            TunerServiceImpl tunerServiceImpl = this.this$0;
            sb.append(tunerServiceImpl.mCurrentUser);
            sb.append(", newUser= ");
            sb.append(i);
            LogUtil.i("TunerService", sb.toString());
            tunerServiceImpl.mCurrentUser = i;
            for (String str : tunerServiceImpl.mTunableLookup.keySet()) {
                String stringForUser = Settings.Secure.getStringForUser(tunerServiceImpl.mContentResolver, str, tunerServiceImpl.mCurrentUser);
                if (QsSettingsValueProxy.KEY_TILES_SETTING.equals(str)) {
                    LogUtil.i("TunerService", "reloadAll, mCurrentUser = " + tunerServiceImpl.mCurrentUser + ", value = " + stringForUser);
                }
                Iterator it = ((Set) tunerServiceImpl.mTunableLookup.get(str)).iterator();
                while (it.hasNext()) {
                    ((TunerService.Tunable) it.next()).onTuningChanged(str, stringForUser);
                }
            }
            Observer observer = tunerServiceImpl.mObserver;
            if (tunerServiceImpl.mListeningUris.size() == 0) {
                return;
            }
            tunerServiceImpl.mContentResolver.unregisterContentObserver(observer);
            Iterator it2 = tunerServiceImpl.mListeningUris.keySet().iterator();
            while (it2.hasNext()) {
                tunerServiceImpl.mContentResolver.registerContentObserver((Uri) it2.next(), false, observer, tunerServiceImpl.mCurrentUser);
            }
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    @Override // com.android.systemui.tuner.TunerService
    public final void setValue(int i, String str) {
        Settings.Secure.putIntForUser(this.mContentResolver, str, i, this.mCurrentUser);
    }
}
