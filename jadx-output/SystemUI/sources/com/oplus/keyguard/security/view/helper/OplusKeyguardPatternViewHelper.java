package com.oplus.keyguard.security.view.helper;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardPatternViewController$patternViewStealModeCallback$1;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardPatternViewHelper {
    private static final String KEYGUARD_SHOW_PATTERN_TRACE = "keyguard_show_pattern_trace";
    private static final String TAG = "OplusKeyguardPatternViewHelper";
    private static Context mContext;
    public static boolean mIsRegistered;
    public static final OplusKeyguardPatternViewHelper INSTANCE = new OplusKeyguardPatternViewHelper();
    private static AtomicBoolean mKeyguardPatternStealMode = new AtomicBoolean(false);
    private static final List<IPatternViewStealModeCallback> mPatternViewStealModeListeners = new ArrayList();
    private static final ContentObserver mPatternTraceObserver = new OplusKeyguardPatternViewHelper$mPatternTraceObserver$1(null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface IPatternViewStealModeCallback {
    }

    public static final void access$dispatchPatternViewModeChanged(OplusKeyguardPatternViewHelper oplusKeyguardPatternViewHelper, boolean z) {
        oplusKeyguardPatternViewHelper.getClass();
        List<IPatternViewStealModeCallback> list = mPatternViewStealModeListeners;
        synchronized (list) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((OplusKeyguardPatternViewController$patternViewStealModeCallback$1) ((IPatternViewStealModeCallback) it.next())).onPatternStealModeChanged(z);
            }
        }
    }

    private final void getStealModeFromSetting() {
        Context context = mContext;
        if (context != null) {
            int secureIntValue = MultiUserContentHelper.Companion.getSecureIntValue(context, KEYGUARD_SHOW_PATTERN_TRACE, 1);
            OplusLockIconView$$ExternalSyntheticOutline0.m(secureIntValue, "getStealModeFromSetting, traceEnable=", TAG);
            mKeyguardPatternStealMode.set(secureIntValue != 1);
        }
    }

    public final void addStealModeCallback(IPatternViewStealModeCallback iPatternViewStealModeCallback) {
        List<IPatternViewStealModeCallback> list = mPatternViewStealModeListeners;
        synchronized (list) {
            if (!list.contains(iPatternViewStealModeCallback)) {
                list.add(iPatternViewStealModeCallback);
            }
        }
    }

    public final AtomicBoolean getPatternStealMode() {
        return mKeyguardPatternStealMode;
    }

    public final void init(Context context) {
        if (mIsRegistered) {
            return;
        }
        mContext = context.getApplicationContext();
        getStealModeFromSetting();
        Context context2 = mContext;
        if (context2 != null) {
            MultiUserContentHelper.Companion.registerForUserSwitch(context2, Settings.Secure.getUriFor(KEYGUARD_SHOW_PATTERN_TRACE), false, mPatternTraceObserver, -2);
        }
        mIsRegistered = true;
    }

    public final void removeStealModeCallback(IPatternViewStealModeCallback iPatternViewStealModeCallback) {
        List<IPatternViewStealModeCallback> list = mPatternViewStealModeListeners;
        synchronized (list) {
            list.remove(iPatternViewStealModeCallback);
        }
    }
}
