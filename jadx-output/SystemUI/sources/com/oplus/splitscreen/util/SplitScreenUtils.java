package com.oplus.splitscreen.util;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.OplusActivityManager;
import android.app.OplusUXIconLoader;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import android.util.Slog;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.CounterRotator;
import com.android.wm.shell.shared.TransitionUtil;
import com.oplus.app.OPlusAccessControlManager;
import com.oplus.app.OplusAppInfo;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusKeyboardShortcutsDataSourceConstants;
import com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SplitScreenUtils {
    public static final String[] RECOMMEND_APP_LIST = {"com.tencent.mm", "com.ss.android.ugc.aweme", "com.tencent.mobileqq", "com.coloros.gallery3d", OplusKeyboardShortcutsDataSourceConstants.CALCULATOR_PACKAGE_NAME, "com.taobao.taobao", "com.heytap.browser", "com.tencent.qqlive", "com.qiyi.video", "com.google.android.youtube", "com.whatsapp", "com.facebook.katana", "com.android.chrome", "com.google.android.apps.messaging", "com.android.mms", "com.coloros.note", OplusKeyboardShortcutsDataSourceConstants.FILE_MANAGER_PACKAGE_NAME};
    public static final ConcurrentHashMap mRecommendMap = new ConcurrentHashMap();
    public static boolean mShouldUpdateRecommendAppLIst;
    public static Pair sPendingUpdateRecommendAppPair;
    public static volatile Method sSetDarkFilterMethod;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.splitscreen.util.SplitScreenUtils$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    class AnonymousClass1 extends IRemoteTransition.Stub {
        final ArrayMap<IBinder, Runnable> mFinishRunnables = new ArrayMap<>();
        final /* synthetic */ IRemoteAnimationRunner val$runner;

        public AnonymousClass1(IRemoteAnimationRunner iRemoteAnimationRunner) {
            this.val$runner = iRemoteAnimationRunner;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$startAnimation$0(CounterRotator counterRotator, CounterRotator counterRotator2, TransitionInfo transitionInfo, ArrayMap arrayMap, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            counterRotator.cleanUp(transaction);
            counterRotator2.cleanUp(transaction);
            transitionInfo.releaseAllSurfaces();
            arrayMap.clear();
            try {
                iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, transaction);
                transaction.close();
            } catch (RemoteException e) {
                Log.e("SplitScreenUtils", "Failed to call app controlled animation finished callback", e);
            }
        }

        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            Runnable runnableRemove;
            synchronized (this.mFinishRunnables) {
                runnableRemove = this.mFinishRunnables.remove(iBinder2);
            }
            transaction.close();
            transitionInfo.releaseAllSurfaces();
            if (runnableRemove == null) {
                return;
            }
            this.val$runner.onAnimationCancelled();
            runnableRemove.run();
        }

        public void onTransitionAbort() {
        }

        public void onTransitionConsumed(IBinder iBinder, boolean z) {
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x0172  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0258 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void startAnimation(final android.os.IBinder r25, android.window.TransitionInfo r26, android.view.SurfaceControl.Transaction r27, android.window.IRemoteTransitionFinishedCallback r28) {
            /*
                Method dump skipped, instructions count: 621
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.splitscreen.util.SplitScreenUtils.AnonymousClass1.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.window.IRemoteTransitionFinishedCallback):void");
        }

        public void takeOverAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback, WindowAnimationState[] windowAnimationStateArr) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Record {
        public long accessTime;
        public long count = 1;
        public String packageName;

        public Record(String str, long j) {
            this.packageName = str;
            this.accessTime = j;
        }
    }

    public static List<OplusAppInfo> getAllTopAppInfo() {
        try {
            return new OplusActivityManager().getAllTopAppInfos();
        } catch (Throwable th) {
            LogUtil.debugD("SplitScreenUtils", "getAllTopAppInfo t:" + th.getMessage());
            return null;
        }
    }

    private static List<String> getHideAppsInfo() {
        ArrayList arrayList = new ArrayList();
        Map accessControlAppsInfo = OPlusAccessControlManager.getInstance().getAccessControlAppsInfo("type_hide", ActivityManager.getCurrentUser());
        if (accessControlAppsInfo != null && !accessControlAppsInfo.isEmpty() && accessControlAppsInfo.keySet() != null && !accessControlAppsInfo.keySet().isEmpty()) {
            Iterator it = accessControlAppsInfo.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        }
        return arrayList;
    }

    public static Pair<String, String> getPendingUpdateRecommendAppPair() {
        return sPendingUpdateRecommendAppPair;
    }

    public static void initRecommendAppList(Context context) {
        if (SplitToggleHelper.getInstance().mHasLargeScreenFeature) {
            Slog.d("SplitScreenUtils", "initRecommendAppList in user " + ActivityManager.getCurrentUser());
            mRecommendMap.clear();
            Map<String, ?> all = context.getSharedPreferences("recommendApps_" + ActivityManager.getCurrentUser(), 0).getAll();
            if (all == null || all.isEmpty()) {
                return;
            }
            for (String str : all.keySet()) {
                Set set = (Set) all.get(str);
                ArrayList arrayList = new ArrayList();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    String[] strArrSplit = ((String) it.next()).split("\\|", 3);
                    String str2 = strArrSplit[0];
                    String str3 = strArrSplit[1];
                    String str4 = strArrSplit[2];
                    Record record = new Record();
                    record.packageName = str2;
                    record.count = Long.parseLong(str3);
                    record.accessTime = Long.parseLong(str4);
                    arrayList.add(record);
                    mRecommendMap.put(str, arrayList);
                }
            }
        }
    }

    public static boolean isAppInstalled(Context context, String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        if (context == null || str.isEmpty()) {
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            LogUtil.debugE("SplitScreenUtils", "package name not found");
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static boolean isLayoutDirectionRtl() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public static void sendRecommendAppListToLauncher(Context context, String str) {
        ConcurrentHashMap concurrentHashMap = mRecommendMap;
        if (concurrentHashMap == null) {
            return;
        }
        Slog.i("SplitScreenUtils", "sendRecommendAppListToLauncher sidePkgName =" + str);
        List arrayList = new ArrayList();
        if (!concurrentHashMap.isEmpty() && concurrentHashMap.containsKey(str)) {
            arrayList = (List) concurrentHashMap.get(str);
            if (arrayList == null) {
                return;
            } else {
                Collections.sort(arrayList, new SplitScreenUtils$$ExternalSyntheticLambda0());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            String str2 = ((Record) arrayList.get(i)).packageName;
            if (!str2.equals(str) && isAppInstalled(context, str2) && context.getPackageManager().getLaunchIntentForPackage(str2) != null) {
                arrayList2.add(str2);
            }
            if (arrayList2.size() >= 9) {
                break;
            }
        }
        if (arrayList2.size() < 9) {
            int size = 9 - arrayList2.size();
            for (int i2 = 0; i2 < 17; i2++) {
                String str3 = RECOMMEND_APP_LIST[i2];
                if (isAppInstalled(context, str3) && !arrayList2.contains(str3) && size > 0 && !str.equals(str3)) {
                    arrayList2.add(str3);
                    size--;
                }
            }
        }
        List<String> hideAppsInfo = getHideAppsInfo();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            try {
                if (!hideAppsInfo.contains(arrayList2.get(i3))) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("package", arrayList2.get(i3));
                    jSONArray.put(jSONObject2);
                }
            } catch (JSONException unused) {
                LogUtil.debugE("SplitScreenUtils", "error in jsonobject");
                return;
            }
        }
        jSONObject.put(OplusKeyBoardUtils.SOURCE, 3);
        jSONObject.put("receive_click_event", true);
        jSONObject.put("data", jSONArray);
        Slog.d("SplitScreenUtils", " jsondata is " + jSONObject.toString());
        try {
            context.getContentResolver().call("com.android.launcher.OplusFavoritesProvider", "update_docker_extra_item", jSONObject.toString(), new Bundle());
        } catch (Exception e) {
            LogUtil.debugE("SplitScreenUtils", "sendRecommendAppListToLauncher " + e);
        }
    }

    public static void setDarkFilter(Context context, Drawable drawable) {
        boolean z = (context.createContextAsUser(new UserHandle(ActivityManager.getCurrentUser()), 0).getResources().getConfiguration().uiMode & 48) == 32;
        LogUtil.debugD("SplitScreenUtils", "setDarkFilter: isDarkMode = " + z);
        if (z) {
            try {
                Method declaredMethod = sSetDarkFilterMethod;
                if (declaredMethod == null) {
                    declaredMethod = Class.forName("android.app.OplusUXIconLoader").getDeclaredMethod("setDarkFilterToDrawable", Drawable.class, Boolean.TYPE);
                    declaredMethod.setAccessible(true);
                    sSetDarkFilterMethod = declaredMethod;
                }
                declaredMethod.invoke(OplusUXIconLoader.getLoader(), drawable, Boolean.valueOf(z));
            } catch (Exception e) {
                LogUtil.debugD("SplitScreenUtils", "setDarkFilter: Exception = " + e.toString());
            }
        }
    }

    public static void setPendingUpdateRecommendAppPair(Pair<String, String> pair) {
        if (SplitToggleHelper.getInstance().mHasLargeScreenFeature) {
            sPendingUpdateRecommendAppPair = pair;
        }
    }

    public static void setShouldUpdateRecommendAppList(boolean z) {
        if (SplitToggleHelper.getInstance().mHasLargeScreenFeature) {
            mShouldUpdateRecommendAppLIst = z;
        }
    }

    public static void setTransitionNone(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("SPLIT_SCREEN_TRANSITION_NONE", true);
        bundle.putBundle("androidx.activity.extra", bundle2);
    }

    public static IRemoteTransition toRemoteTransition(IRemoteAnimationRunner iRemoteAnimationRunner) {
        return new AnonymousClass1(iRemoteAnimationRunner);
    }

    public static void updateRecommendAppList(String str, String str2) {
        ConcurrentHashMap concurrentHashMap;
        if (!SplitToggleHelper.getInstance().mHasLargeScreenFeature || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (concurrentHashMap = mRecommendMap) == null || str.equals(str2)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!concurrentHashMap.isEmpty() && concurrentHashMap.containsKey(str2)) {
            Slog.d("SplitScreenUtils", "update record");
            List list = (List) concurrentHashMap.get(str2);
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        list.add(new Record(str, jCurrentTimeMillis));
                        break;
                    }
                    Record record = (Record) it.next();
                    if (record.packageName.equals(str)) {
                        record.count++;
                        record.accessTime = jCurrentTimeMillis;
                        break;
                    }
                }
            } else {
                return;
            }
        } else {
            Slog.d("SplitScreenUtils", "create new record");
            Record record2 = new Record(str, jCurrentTimeMillis);
            ArrayList arrayList = new ArrayList();
            arrayList.add(record2);
            concurrentHashMap.put(str2, arrayList);
        }
        ConcurrentHashMap concurrentHashMap2 = mRecommendMap;
        if (concurrentHashMap2.isEmpty() || !concurrentHashMap2.containsKey(str)) {
            Slog.d("SplitScreenUtils", "create new record");
            Record record3 = new Record(str2, jCurrentTimeMillis);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(record3);
            concurrentHashMap2.put(str, arrayList2);
            return;
        }
        Slog.d("SplitScreenUtils", "update record");
        List<Record> list2 = (List) concurrentHashMap2.get(str);
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (Record record4 : list2) {
            if (record4.packageName.equals(str2)) {
                record4.count++;
                record4.accessTime = jCurrentTimeMillis;
                return;
            }
        }
        list2.add(new Record(str2, jCurrentTimeMillis));
    }

    public static RemoteAnimationTarget[] wrap(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, ArrayMap arrayMap, Predicate predicate) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (!TransitionUtil.isOrderOnly(change) && predicate.test(change)) {
                arrayList.add(TransitionUtil.newTarget(change, DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, i), transitionInfo, transaction, arrayMap));
            }
        }
        return (RemoteAnimationTarget[]) arrayList.toArray(new RemoteAnimationTarget[arrayList.size()]);
    }

    public static void setTransitionNone(ActivityOptions activityOptions) {
        setTransitionNone(activityOptions.toBundle());
    }
}
