package com.android.systemui.theme;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.res.Configuration;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.materialsdk.uxcolor.UxColorHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ApplyWallpaperColorsTask extends AsyncTask {
    public final ArrayList mColors;
    public final boolean mIsMonoColorChange;
    public final WeakReference mReference;
    public final boolean mSystemColor;

    public ApplyWallpaperColorsTask(Context context, ArrayList arrayList, boolean z, boolean z2) {
        this.mReference = new WeakReference(context);
        this.mColors = arrayList;
        this.mIsMonoColorChange = z2;
        this.mSystemColor = z;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        ContentProviderClient contentProviderClientAcquireContentProviderClient;
        ArrayList arrayList;
        if (this.mSystemColor && this.mReference.get() != null && (arrayList = this.mColors) != null && arrayList.size() > 0) {
            Context context = (Context) this.mReference.get();
            ArrayList<Integer> arrayList2 = this.mColors;
            try {
                contentProviderClientAcquireContentProviderClient = context.getContentResolver().acquireContentProviderClient("com.oplus.uxdesign.uxcolor.material_setting_provider");
                if (contentProviderClientAcquireContentProviderClient != null) {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putIntegerArrayList("key_wallpaper_colors_list", arrayList2);
                        Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("apply_wallpaper_color", null, bundle);
                        if (bundleCall != null) {
                            int i = bundleCall.getInt("key_result_code");
                            String str = "applyWallpaperColors resultCode=" + i + ", newConfig=" + (i == 0 ? (Configuration) bundleCall.getParcelable("key_material_config") : null);
                            if (UxColorHelper.isDebug) {
                                Log.d("UxColorHelper", str);
                            }
                        } else if (UxColorHelper.isDebug) {
                            Log.e("UxColorHelper", "applyWallpaperColors resultBun is null");
                        }
                    } finally {
                    }
                }
                if (contentProviderClientAcquireContentProviderClient != null) {
                    contentProviderClientAcquireContentProviderClient.close();
                }
            } catch (Exception e) {
                String strM = RowInflaterTask$$ExternalSyntheticOutline0.m("applyWallpaperColors err: ", e);
                if (UxColorHelper.isDebug) {
                    Log.e("UxColorHelper", strM, e);
                }
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_COMMON, "ApplyWallpaperColorsTask", "async task doInBackground");
            }
        }
        if (this.mIsMonoColorChange) {
            try {
                contentProviderClientAcquireContentProviderClient = ((Context) this.mReference.get()).getContentResolver().acquireContentProviderClient("com.oplus.uxdesign.UxMachineHelperProvider");
                if (contentProviderClientAcquireContentProviderClient != null) {
                    try {
                        contentProviderClientAcquireContentProviderClient.call("change_wallpapers_of_mono_color", null, null);
                    } finally {
                        try {
                            contentProviderClientAcquireContentProviderClient.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                    }
                }
                if (contentProviderClientAcquireContentProviderClient != null) {
                    contentProviderClientAcquireContentProviderClient.close();
                }
            } catch (Exception e2) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "ApplyWallpaperColorsTask", "monoColorChange err: " + e2, e2);
                }
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        super.onCancelled();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "ApplyWallpaperColorsTask", "onCancelled async task");
        }
    }
}
