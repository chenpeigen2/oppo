package com.android.systemui.toast;

import android.animation.Animator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.util.IconDrawableFactory;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.plugins.ToastPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SystemUIToast implements ToastPlugin.Toast {
    public final Context mContext;
    public int mDefaultGravity;
    public int mDefaultY;
    public final Context mDisplayContext;
    public final Animator mInAnimator;
    public final Animator mOutAnimator;
    public final ToastPlugin.Toast mPluginToast;
    public final CharSequence mText;
    public final View mToastView;

    public SystemUIToast(LayoutInflater layoutInflater, Context context, Context context2, CharSequence charSequence, ToastPlugin.Toast toast, String str, int i, int i2) {
        View viewInflate;
        ApplicationInfo applicationInfoAsUser;
        this.mContext = context;
        this.mDisplayContext = context2;
        this.mText = charSequence;
        this.mPluginToast = toast;
        if (!isPluginToast() || toast.getView() == null) {
            Drawable badgedIcon = null;
            viewInflate = layoutInflater.inflate(R.layout.text_toast, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.text);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.icon);
            textView.setText(charSequence);
            try {
                applicationInfoAsUser = context.getPackageManager().getApplicationInfoAsUser(str, 0, i);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("SystemUIToast", "Package name not found package=" + str + " user=" + i);
                applicationInfoAsUser = null;
            }
            if (applicationInfoAsUser == null || applicationInfoAsUser.targetSdkVersion >= 31) {
                Context context3 = this.mContext;
                if (context3.getApplicationContext() instanceof Application) {
                    try {
                        PackageManager packageManager = context3.getPackageManager();
                        ApplicationInfo applicationInfoAsUser2 = packageManager.getApplicationInfoAsUser(str, PackageManager.ApplicationInfoFlags.of(128L), i);
                        if (applicationInfoAsUser2 != null && ((applicationInfoAsUser2.flags & 129) == 0 || packageManager.getLaunchIntentForPackage(applicationInfoAsUser2.packageName) != null)) {
                            badgedIcon = IconDrawableFactory.newInstance(context3).getBadgedIcon(applicationInfoAsUser2, UserHandle.getUserId(applicationInfoAsUser2.uid));
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        Log.e("SystemUIToast", "Couldn't find application info for packageName=" + str + " userId=" + i);
                    }
                }
                if (badgedIcon == null) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setImageDrawable(badgedIcon);
                    if (applicationInfoAsUser == null) {
                        Log.d("SystemUIToast", "No appInfo for pkg=" + str + " usr=" + i);
                    } else if (applicationInfoAsUser.labelRes != 0) {
                        try {
                            imageView.setContentDescription(this.mContext.getPackageManager().getResourcesForApplication(applicationInfoAsUser, new Configuration(this.mContext.getResources().getConfiguration())).getString(applicationInfoAsUser.labelRes));
                        } catch (PackageManager.NameNotFoundException unused3) {
                            Log.d("SystemUIToast", "Cannot find application resources for icon label.");
                        }
                    }
                }
            } else {
                textView.setMaxLines(Integer.MAX_VALUE);
                viewInflate.findViewById(R.id.icon).setVisibility(8);
            }
        } else {
            viewInflate = toast.getView();
        }
        this.mToastView = viewInflate;
        ToastPlugin.Toast toast2 = this.mPluginToast;
        this.mInAnimator = (!isPluginToast() || toast2.getInAnimation() == null) ? ToastDefaultAnimation.Companion.toastIn(getView()) : toast2.getInAnimation();
        ToastPlugin.Toast toast3 = this.mPluginToast;
        this.mOutAnimator = (!isPluginToast() || toast3.getOutAnimation() == null) ? ToastDefaultAnimation.Companion.toastOut(getView()) : toast3.getOutAnimation();
        onOrientationChange(i2);
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getGravity() {
        if (isPluginToast()) {
            ToastPlugin.Toast toast = this.mPluginToast;
            if (toast.getGravity() != null) {
                return toast.getGravity();
            }
        }
        return Integer.valueOf(this.mDefaultGravity);
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getHorizontalMargin() {
        if (isPluginToast()) {
            ToastPlugin.Toast toast = this.mPluginToast;
            if (toast.getHorizontalMargin() != null) {
                return toast.getHorizontalMargin();
            }
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @Nullable
    public Animator getInAnimation() {
        return this.mInAnimator;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @Nullable
    public Animator getOutAnimation() {
        return this.mOutAnimator;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getVerticalMargin() {
        if (isPluginToast()) {
            ToastPlugin.Toast toast = this.mPluginToast;
            if (toast.getVerticalMargin() != null) {
                return toast.getVerticalMargin();
            }
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public View getView() {
        return this.mToastView;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getXOffset() {
        if (isPluginToast()) {
            ToastPlugin.Toast toast = this.mPluginToast;
            if (toast.getXOffset() != null) {
                return toast.getXOffset();
            }
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    @NonNull
    public Integer getYOffset() {
        if (isPluginToast()) {
            ToastPlugin.Toast toast = this.mPluginToast;
            if (toast.getYOffset() != null) {
                return toast.getYOffset();
            }
        }
        return Integer.valueOf(this.mDefaultY);
    }

    public final boolean isPluginToast() {
        return this.mPluginToast != null;
    }

    @Override // com.android.systemui.plugins.ToastPlugin.Toast
    public final void onOrientationChange(int i) {
        ToastPlugin.Toast toast = this.mPluginToast;
        if (toast != null) {
            toast.onOrientationChange(i);
        }
        this.mDefaultY = this.mDisplayContext.getResources().getDimensionPixelSize(17105863);
        this.mDefaultGravity = this.mDisplayContext.getResources().getInteger(android.R.integer.leanback_setup_alpha_activity_out_bkg_delay);
    }
}
