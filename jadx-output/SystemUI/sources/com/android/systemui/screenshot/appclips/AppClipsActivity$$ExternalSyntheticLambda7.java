package com.android.systemui.screenshot.appclips;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.CheckBox;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.lifecycle.Observer;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.screenshot.appclips.InternalBacklinksData;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsActivity$$ExternalSyntheticLambda7 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppClipsActivity f$0;

    public /* synthetic */ AppClipsActivity$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        int i = this.$r8$classId;
        AppClipsActivity appClipsActivity = this.f$0;
        switch (i) {
            case 0:
                appClipsActivity.setScreenshot((Bitmap) obj);
                break;
            case 1:
                appClipsActivity.setBacklinksData((List) obj);
                break;
            case 2:
                InternalBacklinksData internalBacklinksData = (InternalBacklinksData) obj;
                appClipsActivity.mBacklinksDataTextView.setText(internalBacklinksData.getDisplayLabel());
                Drawable appIcon = internalBacklinksData.getAppIcon();
                int dimensionPixelSize = appClipsActivity.getResources().getDimensionPixelSize(R.dimen.appclips_backlinks_icon_size);
                Rect rect = new Rect();
                rect.set(0, 0, dimensionPixelSize, dimensionPixelSize);
                appIcon.setBounds(rect);
                Drawable drawable = appClipsActivity.mBacklinksDataTextView.getCompoundDrawablesRelative()[2];
                if (((List) appClipsActivity.mViewModel.getBacklinksLiveData().getValue()).size() > 1 && drawable == null) {
                    drawable = AppCompatResources.getDrawable(appClipsActivity, R.drawable.arrow_pointing_down);
                    drawable.setBounds(rect);
                    drawable.setTint(Utils.getColorAttr(android.R.attr.textColorSecondary, appClipsActivity).getDefaultColor());
                }
                appClipsActivity.mBacklinksDataTextView.setCompoundDrawablesRelative(appIcon, null, drawable, null);
                appClipsActivity.mBacklinksIncludeDataCheckBox.setOnCheckedChangeListener(null);
                boolean z = internalBacklinksData instanceof InternalBacklinksData.CrossProfileError;
                CheckBox checkBox = appClipsActivity.mBacklinksIncludeDataCheckBox;
                if (z) {
                    checkBox.setEnabled(false);
                    appClipsActivity.mBacklinksIncludeDataCheckBox.setChecked(false);
                    appClipsActivity.mBacklinksIncludeDataCheckBox.setAlpha(0.5f);
                    appClipsActivity.mBacklinksCrossProfileError.setVisibility(0);
                } else {
                    checkBox.setEnabled(true);
                    appClipsActivity.mBacklinksIncludeDataCheckBox.setChecked(true);
                    appClipsActivity.mBacklinksIncludeDataCheckBox.setAlpha(1.0f);
                    appClipsActivity.mBacklinksCrossProfileError.setVisibility(8);
                }
                CheckBox checkBox2 = appClipsActivity.mBacklinksIncludeDataCheckBox;
                AppClipsActivity$$ExternalSyntheticLambda6 appClipsActivity$$ExternalSyntheticLambda6 = new AppClipsActivity$$ExternalSyntheticLambda6();
                appClipsActivity$$ExternalSyntheticLambda6.f$0 = appClipsActivity;
                VarHandle.storeStoreFence();
                checkBox2.setOnCheckedChangeListener(appClipsActivity$$ExternalSyntheticLambda6);
                break;
            case 3:
                appClipsActivity.setResultThenFinish((Uri) obj);
                break;
            default:
                appClipsActivity.setErrorThenFinish(((Integer) obj).intValue());
                break;
        }
    }
}
