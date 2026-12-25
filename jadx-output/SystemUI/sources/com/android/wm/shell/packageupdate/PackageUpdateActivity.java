package com.android.wm.shell.packageupdate;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.android.wm.shell.R;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PackageUpdateActivity extends FragmentActivity {
    private static final String ICON = "icon";
    private static final String SYSTEM_UI_PACKAGE_NAME = "com.android.systemui";
    private static final String UPDATING_APP = "updating app";
    public static final Companion Companion = new Companion(null);
    private static final ComponentName activityComponent = new ComponentName("com.android.systemui", PackageUpdateActivity.class.getName());

    private final void createIcon(Intent intent) {
        Bitmap bitmap = (Bitmap) intent.getParcelableExtra(ICON, Bitmap.class);
        if (bitmap != null) {
            ImageView imageView = (ImageView) requireViewById(R.id.veil_application_icon);
            imageView.setImageBitmap(bitmap);
            imageView.setContentDescription(null);
        }
    }

    public static final ComponentName getActivityComponent() {
        return Companion.getActivityComponent();
    }

    public static final boolean isPackageUpdateActivityComponent(ComponentName componentName) {
        return Companion.isPackageUpdateActivityComponent(componentName);
    }

    private final void setWindowTitle(Intent intent) {
        Object obj = (CharSequence) intent.getParcelableExtra(UPDATING_APP, CharSequence.class);
        if (obj == null) {
            obj = "SystemUI";
        }
        setTitle(obj + getString(R.string.package_update_text));
    }

    private final void setupStaticProgressIndicator() {
        if (Settings.Global.getFloat(getContentResolver(), VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f) == 0.0f) {
            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) requireViewById(R.id.circular_progress_indicator);
            circularProgressIndicator.setIndeterminate(false);
            circularProgressIndicator.setProgress(70);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(R.style.OplusPackageUpdateActivityTheme);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        super.onCreate(bundle);
        setContentView(R.layout.oplus_package_update_activity);
        createIcon(getIntent());
        setWindowTitle(getIntent());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getActivityComponent$annotations() {
        }

        public final Intent createIntent(Context context, int i, int i2, Bitmap bitmap, CharSequence charSequence) {
            Intent intent = new Intent(context, (Class<?>) PackageUpdateActivity.class);
            intent.setData(Uri.parse("packageupdate://task/" + i2));
            intent.putExtra("android.intent.extra.user_handle", i);
            intent.putExtra(PackageUpdateActivity.ICON, bitmap);
            intent.putExtra(PackageUpdateActivity.UPDATING_APP, charSequence);
            return intent;
        }

        public final ComponentName getActivityComponent() {
            return PackageUpdateActivity.activityComponent;
        }

        public final boolean isPackageUpdateActivityComponent(ComponentName componentName) {
            return Intrinsics.areEqual(componentName, getActivityComponent());
        }

        private Companion() {
        }
    }
}
