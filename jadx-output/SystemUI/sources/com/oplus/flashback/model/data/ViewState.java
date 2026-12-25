package com.oplus.flashback.model.data;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.android.systemui.R;
import com.oplus.compat.content.ContextNative;
import com.oplus.compat.utils.util.UnSupportedApiVersionException;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.manager.OplusTrackManager;
import com.oplus.flashback.observer.ZoomWindowObserver;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.multiapp.OplusMultiAppManager;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ViewState {
    public Bundle data;
    public Intent intent;
    public boolean isTop;
    public int layoutId;
    public String packageName;
    public String reason;
    public int state;
    public View view;

    public synchronized Bundle getData() {
        return this.data;
    }

    public String getLinkedAppName() {
        Intent intent;
        String str = this.packageName;
        return (!ConfigurationManager.PACKAGENAME_AIRVIEW.equals(str) || (intent = this.intent) == null || intent.getComponent() == null || this.intent.getComponent().getPackageName() == null) ? str : this.intent.getComponent().getPackageName();
    }

    public synchronized String getReason() {
        return this.reason;
    }

    public synchronized Intent getReturnIntent() {
        return this.intent;
    }

    public synchronized int getState() {
        return this.state;
    }

    public View getTopIcon() {
        return this.view.findViewById(R.id.iv_top_icon);
    }

    public final synchronized boolean isDestroyed() {
        return this.state == 4;
    }

    public final synchronized boolean isShowing() {
        boolean z;
        int i = this.state;
        z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        return z;
    }

    public final synchronized boolean isTop() {
        return this.isTop;
    }

    public final void openClientApp(Context context) {
        List multiAppList;
        synchronized (this) {
            try {
                if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_VIEW_CLICK) {
                    LogUtils.d("FlashViewsWindowManager", "start activity: " + this.intent);
                }
                if (this.intent == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                if (ZoomWindowObserver.INSTANCE.shouldReturnZoomWindow(getLinkedAppName())) {
                    bundle.putInt("android.activity.windowingMode", 100);
                    this.intent.addFlags(268435456);
                }
                if (FlashViewUtil.listAllowed == null) {
                    FlashViewUtil.listAllowed = OplusMultiAppManager.getInstance().getMultiAppList(1);
                }
                try {
                    String linkedAppName = getLinkedAppName();
                    List list = FlashViewUtil.listAllowed;
                    boolean z = list != null && list.contains(linkedAppName) && (multiAppList = OplusMultiAppManager.getInstance().getMultiAppList(0)) != null && multiAppList.contains(linkedAppName);
                    Intent intent = this.intent;
                    if (z) {
                        ContextNative.startActivity(intent);
                    } else {
                        context.startActivity(intent, bundle);
                    }
                } catch (UnSupportedApiVersionException e) {
                    e.printStackTrace();
                }
                OplusTrackManager.trackClickEvent(getLinkedAppName(), "7");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void setData(Bundle bundle) {
        try {
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d("FlashViewsWindowManager", "setData: " + bundle);
            }
            this.data = bundle;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setReturnIntent(Intent intent) {
        try {
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d("FlashViewsWindowManager", "setReturnIntent: " + intent);
            }
            this.intent = intent;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void setState(int i, String str) {
        synchronized (this) {
            this.state = i;
            this.reason = str;
        }
        OplusTrackManager.trackViewStateChanged(this);
    }

    public void setTop(boolean z) {
        synchronized (this) {
            try {
                if (!this.isTop && !z) {
                    throw new IllegalArgumentException("can't set untop when view is not top: " + this);
                }
                if (z && !isShowing()) {
                    throw new IllegalArgumentException("can't set top when view is not showing: " + this);
                }
                this.isTop = z;
            } catch (Throwable th) {
                throw th;
            }
        }
        OplusTrackManager.trackClickEvent(getLinkedAppName(), z ? "8" : "9");
    }

    public final String toDetailString() {
        StringBuilder sb = new StringBuilder("ViewState{pkg=");
        synchronized (this) {
            sb.append(getLinkedAppName());
            sb.append(", view=");
            sb.append(this.view);
            sb.append(", layout=");
            sb.append(this.layoutId);
            sb.append(", state=");
            sb.append(this.state);
            sb.append(", isTop=");
            sb.append(this.isTop);
            sb.append(", reason=");
            sb.append(this.reason);
            sb.append(", intent=");
            sb.append(this.intent);
        }
        sb.append("}");
        return sb.toString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewState{pkg=");
        synchronized (this) {
            sb.append(getLinkedAppName());
            sb.append(", layout=");
            sb.append(this.layoutId);
            sb.append(", state=");
            sb.append(this.state);
            sb.append(", isTop=");
            sb.append(this.isTop);
            sb.append(", reason=");
            sb.append(this.reason);
        }
        sb.append("}");
        return sb.toString();
    }
}
