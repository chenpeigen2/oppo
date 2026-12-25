package com.oplus.systemui.keyguard.wallpaper.pictorial.view;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.RemoteViews;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.widget.LockscreenWidget;
import com.android.keyguard.widget.RenderLockscreenWidget;
import com.android.systemui.R;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WidgetViewPagerAdapter extends RecyclerView.Adapter {
    public static final Companion Companion = new Companion();
    public static final String LOTTIE_BG = "lottieBg";
    public static final String LOTTIE_BG_ONCE = "lottieBgOnce";
    public static final String TAG = "WidgetViewPagerAdapter";
    private final Context context;
    private final LockscreenWidget lockscreenWidget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WidgetViewHolder extends RecyclerView.ViewHolder {
        private final SpacesWidgetContainer spaceFrame;

        public WidgetViewHolder(View view) {
            super(view);
            View viewFindViewById = view.findViewById(R.id.widget_frame);
            this.spaceFrame = viewFindViewById instanceof SpacesWidgetContainer ? (SpacesWidgetContainer) viewFindViewById : null;
        }

        public final SpacesWidgetContainer getSpaceFrame() {
            return this.spaceFrame;
        }
    }

    public WidgetViewPagerAdapter(Context context, LockscreenWidget lockscreenWidget) {
        this.context = context;
        this.lockscreenWidget = lockscreenWidget;
    }

    public final void findAndRenderImageView(View view, HashMap map) {
        if (Intrinsics.areEqual(view.getTag(), LOTTIE_BG) || Intrinsics.areEqual(view.getTag(), LOTTIE_BG_ONCE)) {
            if (map.get(Integer.valueOf(view.getId())) == null) {
                return;
            }
            try {
                SpaceLottieAnimationView spaceLottieAnimationView = new SpaceLottieAnimationView(this.context, null, 6, 0);
                spaceLottieAnimationView.setAnimation(this.context.getContentResolver().openInputStream(Uri.parse((String) map.get(Integer.valueOf(((RelativeLayout) view).getId())))), (String) null);
                spaceLottieAnimationView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(9, -1);
                layoutParams.addRule(10, -1);
                ((RelativeLayout) view).addView(spaceLottieAnimationView, layoutParams);
                if (Intrinsics.areEqual(((RelativeLayout) view).getTag(), LOTTIE_BG_ONCE)) {
                    spaceLottieAnimationView.setRepeatCount(0);
                } else {
                    spaceLottieAnimationView.setRepeatCount(-1);
                }
                spaceLottieAnimationView.playAnimation();
                return;
            } catch (Exception e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    String message = e.getMessage();
                    Log.d("SystemUi--Keyguard", "WidgetViewPagerAdapter-->".concat(message != null ? message : ""));
                    return;
                }
                return;
            }
        }
        try {
            try {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    findAndRenderImageView(viewGroup.getChildAt(i), map);
                }
            } catch (Exception unused) {
                ImageView imageView = (ImageView) view;
                if (map.containsKey(Integer.valueOf(imageView.getId()))) {
                    String str = (String) map.get(Integer.valueOf(imageView.getId()));
                    if (str == null || !StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".gif", false)) {
                        imageView.setImageURI(Uri.parse((String) map.get(Integer.valueOf(imageView.getId()))));
                    }
                }
            }
        } catch (Exception e2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                String message2 = e2.getMessage();
                Log.d("SystemUi--Keyguard", "WidgetViewPagerAdapter-->".concat(message2 != null ? message2 : ""));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(WidgetViewHolder widgetViewHolder, int i) {
        SpacesWidgetContainer spaceFrame;
        try {
            LockscreenWidget lockscreenWidget = this.lockscreenWidget;
            RenderLockscreenWidget renderLockscreenWidget = lockscreenWidget.renderLockscreenWidget;
            RemoteViews remoteViews = renderLockscreenWidget != null ? renderLockscreenWidget.widget : null;
            View viewApply = remoteViews != null ? remoteViews.apply(this.context, widgetViewHolder.getSpaceFrame()) : null;
            if (viewApply instanceof ViewGroup) {
                int childCount = ((ViewGroup) viewApply).getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ((ViewGroup) viewApply).getChildAt(i2);
                    HashMap map = lockscreenWidget.renderLockscreenWidget.imgUrls;
                    if (map != null) {
                        childAt.getClass();
                        findAndRenderImageView(childAt, map);
                    }
                }
            }
            if (viewApply == null || (spaceFrame = widgetViewHolder.getSpaceFrame()) == null) {
                return;
            }
            spaceFrame.addWidgetsWithUserControls(lockscreenWidget.contentId, viewApply);
        } catch (Exception e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sb = new StringBuilder("WidgetViewPagerAdapter-->");
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                ExifInterface$$ExternalSyntheticOutline1.m(sb, message, "SystemUi--Keyguard");
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WidgetViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.widget_item, viewGroup, false);
        viewM.getClass();
        WidgetViewHolder widgetViewHolder = new WidgetViewHolder(viewM);
        SpacesWidgetContainer spaceFrame = widgetViewHolder.getSpaceFrame();
        if (spaceFrame != null) {
            spaceFrame.setIsRootNamespace(true);
        }
        return widgetViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((WidgetViewHolder) viewHolder, i, (List<Object>) list);
    }

    public void onBindViewHolder(WidgetViewHolder widgetViewHolder, int i, List<Object> list) {
        if (list.isEmpty()) {
            onBindViewHolder(widgetViewHolder, i);
        }
    }
}
