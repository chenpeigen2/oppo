package com.android.systemui.qs.panels.data.repository;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.BitmapInfo;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.IconKt;
import com.android.systemui.qs.panels.data.repository.AppIconRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppIconRepositoryImpl implements AppIconRepository {
    private final BaseIconFactory appIconFactory;
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends AppIconRepository.Factory {
        @Override // com.android.systemui.qs.panels.data.repository.AppIconRepository.Factory
        /* synthetic */ AppIconRepository create();

        @Override // com.android.systemui.qs.panels.data.repository.AppIconRepository.Factory
        AppIconRepositoryImpl create();
    }

    public AppIconRepositoryImpl(Context context) throws Resources.NotFoundException {
        this.context = context;
        Resources resources = context.getResources();
        this.appIconFactory = new BaseIconFactory(context, resources.getConfiguration().densityDpi, resources.getDimensionPixelSize(R.dimen.qs_edit_mode_app_icon), false, null, 24);
    }

    @Override // com.android.systemui.qs.panels.data.repository.AppIconRepository
    public Icon.Loaded loadIcon(ApplicationInfo applicationInfo) {
        Drawable drawableLoadUnbadgedIcon = applicationInfo.loadUnbadgedIcon(this.context.getPackageManager());
        if (drawableLoadUnbadgedIcon != null) {
            return IconKt.asIcon$default(BitmapInfo.newIcon$default(BaseIconFactory.createBadgedIconBitmap$default(this.appIconFactory, drawableLoadUnbadgedIcon, null, 2, null), this.context, 0, 6), new ContentDescription.Loaded(null), null, null, 6);
        }
        return null;
    }
}
