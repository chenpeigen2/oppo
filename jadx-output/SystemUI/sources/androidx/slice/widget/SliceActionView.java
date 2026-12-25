package androidx.slice.widget;

import android.R;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Switch;
import androidx.slice.core.SliceActionImpl;
import androidx.slice.widget.SliceView;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.VolumePanelDialogDelegate$$ExternalSyntheticLambda0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceActionView extends FrameLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    public static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    public View mActionView;
    public EventInfo mEventInfo;
    public final int mIconSize;
    public final int mImageSize;
    public SliceView.OnSliceActionListener mObserver;
    public ProgressBar mProgressView;
    public SliceActionImpl mSliceAction;
    public final int mTextActionPadding;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ImageToggle extends ImageView implements Checkable, View.OnClickListener {
        public boolean mIsChecked;
        public View.OnClickListener mListener;

        public ImageToggle(Context context) {
            super(context);
            super.setOnClickListener(this);
        }

        @Override // android.widget.Checkable
        public final boolean isChecked() {
            return this.mIsChecked;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            toggle();
        }

        @Override // android.widget.ImageView, android.view.View
        public final int[] onCreateDrawableState(int i) {
            int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
            if (this.mIsChecked) {
                ImageView.mergeDrawableStates(iArrOnCreateDrawableState, SliceActionView.CHECKED_STATE_SET);
            }
            return iArrOnCreateDrawableState;
        }

        @Override // android.widget.Checkable
        public void setChecked(boolean z) {
            if (this.mIsChecked != z) {
                this.mIsChecked = z;
                refreshDrawableState();
                View.OnClickListener onClickListener = this.mListener;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                }
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            this.mListener = onClickListener;
        }

        @Override // android.widget.Checkable
        public final void toggle() {
            setChecked(!this.mIsChecked);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SliceActionLoadingListener {
    }

    public SliceActionView(Context context, RowStyle rowStyle) {
        super(context);
        Resources resources = getContext().getResources();
        this.mIconSize = resources.getDimensionPixelSize(com.android.systemui.R.dimen.abc_slice_icon_size);
        this.mImageSize = resources.getDimensionPixelSize(com.android.systemui.R.dimen.abc_slice_small_image_size);
        this.mTextActionPadding = 0;
        if (rowStyle != null) {
            this.mIconSize = rowStyle.getIconSize();
            this.mImageSize = rowStyle.getImageSize();
            this.mTextActionPadding = rowStyle.getTextActionPadding();
        }
    }

    public SliceActionImpl getAction() {
        return this.mSliceAction;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (this.mSliceAction == null || this.mActionView == null) {
            return;
        }
        sendActionInternal();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.mSliceAction == null || this.mActionView == null) {
            return;
        }
        sendActionInternal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void sendActionInternal() {
        Intent intentPutExtra;
        EventInfo eventInfo;
        SliceActionImpl sliceActionImpl = this.mSliceAction;
        if (sliceActionImpl == null || sliceActionImpl.getActionItem() == null) {
            return;
        }
        try {
            if (this.mSliceAction.isToggle()) {
                boolean zIsChecked = ((Checkable) this.mActionView).isChecked();
                intentPutExtra = new Intent().addFlags(268435456).putExtra("android.app.slice.extra.TOGGLE_STATE", zIsChecked);
                EventInfo eventInfo2 = this.mEventInfo;
                if (eventInfo2 != null) {
                    eventInfo2.state = zIsChecked ? 1 : 0;
                }
            } else {
                intentPutExtra = null;
            }
            this.mSliceAction.getActionItem().fireActionInternal(getContext(), intentPutExtra);
            SliceView.OnSliceActionListener onSliceActionListener = this.mObserver;
            if (onSliceActionListener == null || (eventInfo = this.mEventInfo) == null) {
                return;
            }
            this.mSliceAction.getSliceItem();
            SystemUIDialog systemUIDialog = ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) onSliceActionListener).f$0;
            if (eventInfo.actionType == 2) {
                return;
            }
            systemUIDialog.dismiss();
        } catch (PendingIntent.CanceledException e) {
            View view = this.mActionView;
            if (view instanceof Checkable) {
                view.setSelected(!((Checkable) view).isChecked());
            }
            Log.e("SliceActionView", "PendingIntent for slice cannot be sent", e);
        }
    }

    public final void setAction(SliceActionImpl sliceActionImpl, EventInfo eventInfo, SliceView.OnSliceActionListener onSliceActionListener, int i, SliceActionLoadingListener sliceActionLoadingListener) {
        View view = this.mActionView;
        if (view != null) {
            removeView(view);
            this.mActionView = null;
        }
        View view2 = this.mProgressView;
        if (view2 != null) {
            removeView(view2);
            this.mProgressView = null;
        }
        this.mSliceAction = sliceActionImpl;
        this.mEventInfo = eventInfo;
        this.mObserver = onSliceActionListener;
        this.mActionView = null;
        int i2 = 0;
        if (sliceActionImpl.isDefaultToggle()) {
            Switch r5 = (Switch) LayoutInflater.from(getContext()).inflate(com.android.systemui.R.layout.abc_slice_switch, (ViewGroup) this, false);
            r5.setChecked(sliceActionImpl.mIsChecked);
            r5.setOnCheckedChangeListener(this);
            r5.setMinimumHeight(this.mImageSize);
            r5.setMinimumWidth(this.mImageSize);
            addView(r5);
            if (i != -1) {
                int colorAttr = SliceViewUtil.getColorAttr(R.attr.colorForeground, getContext());
                int[] iArr = CHECKED_STATE_SET;
                int[] iArr2 = FrameLayout.EMPTY_STATE_SET;
                ColorStateList colorStateList = new ColorStateList(new int[][]{iArr, iArr2}, new int[]{i, colorAttr});
                Drawable trackDrawable = r5.getTrackDrawable();
                trackDrawable.setTintList(colorStateList);
                r5.setTrackDrawable(trackDrawable);
                int colorAttr2 = SliceViewUtil.getColorAttr(com.android.systemui.R.attr.colorSwitchThumbNormal, getContext());
                if (colorAttr2 == 0) {
                    colorAttr2 = getContext().getColor(com.android.systemui.R.color.switch_thumb_normal_material_light);
                }
                ColorStateList colorStateList2 = new ColorStateList(new int[][]{iArr, iArr2}, new int[]{i, colorAttr2});
                Drawable thumbDrawable = r5.getThumbDrawable();
                thumbDrawable.setTintList(colorStateList2);
                r5.setThumbDrawable(thumbDrawable);
            }
            this.mActionView = r5;
        } else if (sliceActionImpl.getImageMode() == 6) {
            Button button = new Button(getContext());
            this.mActionView = button;
            button.setText(sliceActionImpl.getTitle());
            addView(this.mActionView);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mActionView.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            this.mActionView.setLayoutParams(layoutParams);
            int i3 = this.mTextActionPadding;
            this.mActionView.setPadding(i3, i3, i3, i3);
            this.mActionView.setOnClickListener(this);
        } else if (sliceActionImpl.getIcon() != null) {
            if (sliceActionImpl.isToggle()) {
                ImageToggle imageToggle = new ImageToggle(getContext());
                imageToggle.setChecked(sliceActionImpl.mIsChecked);
                this.mActionView = imageToggle;
            } else {
                this.mActionView = new ImageView(getContext());
            }
            addView(this.mActionView);
            Drawable drawableLoadDrawable = this.mSliceAction.getIcon().loadDrawable(getContext());
            ((ImageView) this.mActionView).setImageDrawable(drawableLoadDrawable);
            if (i != -1 && this.mSliceAction.getImageMode() == 0 && drawableLoadDrawable != null) {
                drawableLoadDrawable.setTint(i);
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mActionView.getLayoutParams();
            int i4 = this.mImageSize;
            layoutParams2.width = i4;
            layoutParams2.height = i4;
            this.mActionView.setLayoutParams(layoutParams2);
            if (sliceActionImpl.getImageMode() == 0) {
                int i5 = this.mImageSize;
                int i6 = this.mIconSize;
                i2 = i5 == -1 ? i6 / 2 : (i5 - i6) / 2;
            }
            this.mActionView.setPadding(i2, i2, i2, i2);
            this.mActionView.setBackground(SliceViewUtil.getDrawable(getContext(), R.attr.selectableItemBackgroundBorderless));
            this.mActionView.setOnClickListener(this);
        }
        if (this.mActionView != null) {
            this.mActionView.setContentDescription(sliceActionImpl.getContentDescription() != null ? sliceActionImpl.getContentDescription() : sliceActionImpl.getTitle());
        }
    }

    public void setLoading(boolean z) {
        if (z) {
            if (this.mProgressView == null) {
                ProgressBar progressBar = (ProgressBar) LayoutInflater.from(getContext()).inflate(com.android.systemui.R.layout.abc_slice_progress_view, (ViewGroup) this, false);
                this.mProgressView = progressBar;
                addView(progressBar);
            }
            Context context = getContext();
            ProgressBar progressBar2 = this.mProgressView;
            int colorAttr = SliceViewUtil.getColorAttr(com.android.systemui.R.attr.colorControlHighlight, context);
            Drawable indeterminateDrawable = progressBar2.getIndeterminateDrawable();
            if (indeterminateDrawable != null && colorAttr != 0) {
                indeterminateDrawable.setColorFilter(colorAttr, PorterDuff.Mode.MULTIPLY);
                progressBar2.setProgressDrawable(indeterminateDrawable);
            }
        }
        this.mActionView.setVisibility(z ? 8 : 0);
        this.mProgressView.setVisibility(z ? 0 : 8);
    }
}
