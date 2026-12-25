package com.oplus.flexibletask.seekbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.android.wm.shell.R;
import com.coui.appcompat.seekbar.COUISeekBar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class SeekBarView extends FrameLayout {
    private static final int MARGIN_TOP = 8;
    private static final String TAG = "SeekBarView";
    private static final int TOOLBAR_HEIGHT = 40;
    private COUISeekBar mSeekBar;
    private WindowManager.LayoutParams mWindowParams;

    public SeekBarView(Context context) {
        super(context);
    }

    public COUISeekBar getSeekBar() {
        return this.mSeekBar;
    }

    public WindowManager.LayoutParams getWindowParams() {
        return this.mWindowParams;
    }

    public void initWindowParams(Context context, Rect rect, float f) {
        this.mSeekBar = (COUISeekBar) findViewById(R.id.seek_bar);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.mWindowParams = layoutParams;
        layoutParams.type = 2038;
        layoutParams.format = 1;
        layoutParams.flags |= android.R.string.date_and_time;
        layoutParams.privateFlags = 16;
        layoutParams.setFitInsetsTypes(0);
        WindowManager.LayoutParams layoutParams2 = this.mWindowParams;
        layoutParams2.gravity = 8388659;
        layoutParams2.width = rect.width();
        this.mWindowParams.height = -2;
        float f2 = context.getResources().getDisplayMetrics().density;
        WindowManager.LayoutParams layoutParams3 = this.mWindowParams;
        layoutParams3.x = rect.left - ((int) ((rect.width() * (1.0f - f)) / 2.0f));
        layoutParams3.y = rect.top - ((int) (((int) (((40.0f * f2) * r1) / 2.0f)) - (f2 * 8.0f)));
        layoutParams3.setTitle("FlexibleTaskSeekBar");
    }

    public SeekBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
