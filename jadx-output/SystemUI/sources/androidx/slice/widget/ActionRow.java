package androidx.slice.widget;

import android.R;
import android.animation.Animator;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.ArrayUtils;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceAction;
import androidx.slice.core.SliceActionImpl;
import androidx.slice.core.SliceQuery;
import androidx.slice.widget.RemoteInputView;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActionRow extends FrameLayout {
    public LinearLayout mActionsGroup;
    public int mColor;
    public int mIconPadding;
    public int mSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.widget.ActionRow$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ SliceItem val$actionItem;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                this.val$actionItem.fireActionInternal(null, null);
            } catch (PendingIntent.CanceledException e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.slice.widget.ActionRow$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ ActionRow this$0;
        public /* synthetic */ SliceItem val$action;
        public /* synthetic */ SliceItem val$input;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ActionRow actionRow = this.this$0;
            SliceItem sliceItem = this.val$action;
            RemoteInput remoteInput = this.val$input.getRemoteInput();
            actionRow.getClass();
            if (remoteInput == null) {
                return;
            }
            RemoteInputView remoteInputView = null;
            for (ViewParent parent = view.getParent().getParent(); parent != null && (!(parent instanceof View) || (remoteInputView = (RemoteInputView) ((View) parent).findViewWithTag(RemoteInputView.VIEW_TAG)) == null); parent = parent.getParent()) {
            }
            if (remoteInputView == null) {
                return;
            }
            int width = view.getWidth();
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                if (textView.getLayout() != null) {
                    width = Math.min(width, textView.getCompoundPaddingRight() + textView.getCompoundPaddingLeft() + ((int) textView.getLayout().getLineWidth(0)));
                }
            }
            int left = (width / 2) + view.getLeft();
            int height = (view.getHeight() / 2) + view.getTop();
            int width2 = remoteInputView.getWidth();
            int height2 = remoteInputView.getHeight() - height;
            int i = width2 - left;
            int iMax = Math.max(Math.max(left + height, left + height2), Math.max(i + height, i + height2));
            remoteInputView.mRevealCx = left;
            remoteInputView.mRevealCy = height;
            remoteInputView.mRevealR = iMax;
            remoteInputView.setAction(sliceItem);
            remoteInputView.mRemoteInputs = new RemoteInput[]{remoteInput};
            remoteInputView.mRemoteInput = remoteInput;
            remoteInputView.mEditText.setHint(remoteInput.getLabel());
            if (remoteInputView.getVisibility() != 0) {
                Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(remoteInputView, remoteInputView.mRevealCx, remoteInputView.mRevealCy, 0.0f, remoteInputView.mRevealR);
                animatorCreateCircularReveal.setDuration(200L);
                animatorCreateCircularReveal.start();
            }
            remoteInputView.setVisibility(0);
            remoteInputView.mEditText.setInnerFocusable(true);
            RemoteInputView.RemoteEditText remoteEditText = remoteInputView.mEditText;
            remoteEditText.mShowImeOnInputConnection = true;
            remoteEditText.setSelection(remoteEditText.getText().length());
            remoteInputView.mEditText.requestFocus();
            remoteInputView.updateSendButton();
        }
    }

    private void setColor(int i) {
        this.mColor = i;
        for (int i2 = 0; i2 < this.mActionsGroup.getChildCount(); i2++) {
            View childAt = this.mActionsGroup.getChildAt(i2);
            if (((Integer) childAt.getTag()).intValue() == 0) {
                ((ImageView) childAt).setImageTintList(ColorStateList.valueOf(this.mColor));
            }
        }
    }

    public final ImageView addAction(IconCompat iconCompat, boolean z) {
        ImageView imageView = new ImageView(getContext());
        int i = this.mIconPadding;
        imageView.setPadding(i, i, i, i);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageDrawable(iconCompat.loadDrawable(getContext()));
        if (z) {
            imageView.setImageTintList(ColorStateList.valueOf(this.mColor));
        }
        imageView.setBackground(SliceViewUtil.getDrawable(getContext(), R.attr.selectableItemBackground));
        imageView.setTag(Boolean.valueOf(z));
        LinearLayout linearLayout = this.mActionsGroup;
        int i2 = this.mSize;
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(i2, i2, 1.0f));
        return imageView;
    }

    public final void setActions(int i, List list) {
        IconCompat icon;
        removeAllViews();
        this.mActionsGroup.removeAllViews();
        addView(this.mActionsGroup);
        if (i != -1) {
            setColor(i);
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                setVisibility(getChildCount() == 0 ? 8 : 0);
                return;
            }
            SliceAction sliceAction = (SliceAction) it.next();
            if (this.mActionsGroup.getChildCount() >= 5) {
                return;
            }
            SliceActionImpl sliceActionImpl = (SliceActionImpl) sliceAction;
            SliceItem sliceItem = sliceActionImpl.getSliceItem();
            SliceItem actionItem = sliceActionImpl.getActionItem();
            SliceItem sliceItemFind = SliceQuery.find(sliceItem, "input", (String[]) null, (String[]) null);
            SliceItem sliceItemFind2 = SliceQuery.find(sliceItem, "image", (String[]) null, (String[]) null);
            if (sliceItemFind == null || sliceItemFind2 == null) {
                if (sliceAction.getIcon() != null && (icon = sliceAction.getIcon()) != null && actionItem != null) {
                    ImageView imageViewAddAction = addAction(icon, sliceAction.getImageMode() == 0);
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.val$actionItem = actionItem;
                    VarHandle.storeStoreFence();
                    imageViewAddAction.setOnClickListener(anonymousClass1);
                }
            } else if (sliceItemFind.getRemoteInput().getAllowFreeFormInput()) {
                ImageView imageViewAddAction2 = addAction(sliceItemFind2.getIcon(), !ArrayUtils.contains(sliceItemFind2.mHints, "no_tint"));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = this;
                anonymousClass2.val$action = actionItem;
                anonymousClass2.val$input = sliceItemFind;
                VarHandle.storeStoreFence();
                imageViewAddAction2.setOnClickListener(anonymousClass2);
                int i2 = this.mColor;
                Context context = getContext();
                Object obj = RemoteInputView.VIEW_TAG;
                RemoteInputView remoteInputView = (RemoteInputView) LayoutInflater.from(context).inflate(com.android.systemui.R.layout.abc_slice_remote_input, (ViewGroup) this, false);
                remoteInputView.setTag(RemoteInputView.VIEW_TAG);
                remoteInputView.setVisibility(4);
                addView(remoteInputView, new FrameLayout.LayoutParams(-1, -1));
                remoteInputView.setBackgroundColor(i2);
            }
        }
    }
}
