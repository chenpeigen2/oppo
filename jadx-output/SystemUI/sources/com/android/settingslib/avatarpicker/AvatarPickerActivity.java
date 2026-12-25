package com.android.settingslib.avatarpicker;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.EventLog;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable21;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.util.UserIcons;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.google.android.setupcompat.template.FooterButton;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class AvatarPickerActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AvatarAdapter mAdapter;
    public AvatarPhotoController mAvatarPhotoController;
    public FooterButton mDoneButton;
    public boolean mWaitingForActivityResult;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AvatarAdapter extends RecyclerView.Adapter {
        public final int mChoosePhotoPosition;
        public final List mImageDescriptions;
        public final List mImageDrawables;
        public final int mPreselectedImageStartPosition;
        public final TypedArray mPreselectedImages;
        public final int mTakePhotoPosition;
        public final int[] mUserIconColors;
        public int mSelectedPosition = -1;
        public int mLastSelectedPosition = -1;

        public AvatarAdapter() {
            KeyguardManager keyguardManager;
            int i = AvatarPickerActivity.this.getPackageManager().queryIntentActivities(new Intent("android.media.action.IMAGE_CAPTURE"), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS).size() > 0 ? 1 : 0;
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType("image/*");
            int i2 = (AvatarPickerActivity.this.getPackageManager().queryIntentActivities(intent, 0).size() <= 0 || (keyguardManager = (KeyguardManager) AvatarPickerActivity.this.getSystemService(KeyguardManager.class)) == null || keyguardManager.isDeviceLocked()) ? 0 : 1;
            this.mTakePhotoPosition = i != 0 ? 0 : -1;
            this.mChoosePhotoPosition = i2 != 0 ? i != 0 ? 1 : 0 : -1;
            this.mPreselectedImageStartPosition = i + i2;
            this.mPreselectedImages = AvatarPickerActivity.this.getResources().obtainTypedArray(R.array.avatar_images);
            int[] userIconColors = UserIcons.getUserIconColors(AvatarPickerActivity.this.getResources());
            this.mUserIconColors = userIconColors;
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                if (i3 >= this.mPreselectedImages.length()) {
                    if (arrayList.isEmpty()) {
                        for (int i4 : userIconColors) {
                            arrayList.add(UserIcons.getDefaultUserIconInColor(AvatarPickerActivity.this.getResources(), i4));
                        }
                    }
                    this.mImageDrawables = arrayList;
                    this.mImageDescriptions = this.mPreselectedImages.length() > 0 ? Arrays.asList(AvatarPickerActivity.this.getResources().getStringArray(R.array.avatar_image_descriptions)) : null;
                    return;
                }
                Drawable drawable = this.mPreselectedImages.getDrawable(i3);
                if (!(drawable instanceof BitmapDrawable)) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Avatar drawables must be bitmaps");
                    throw null;
                }
                RoundedBitmapDrawable21 roundedBitmapDrawable21Create = RoundedBitmapDrawableFactory.create(AvatarPickerActivity.this.getResources(), ((BitmapDrawable) drawable).getBitmap());
                roundedBitmapDrawable21Create.setCircular(true);
                arrayList.add(roundedBitmapDrawable21Create);
                i3++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return ((ArrayList) this.mImageDrawables).size() + this.mPreselectedImageStartPosition;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            AvatarViewHolder avatarViewHolder = (AvatarViewHolder) viewHolder;
            int i2 = this.mTakePhotoPosition;
            AvatarPickerActivity avatarPickerActivity = AvatarPickerActivity.this;
            if (i == i2) {
                avatarViewHolder.setDrawable(avatarPickerActivity.getDrawable(R.drawable.avatar_take_photo_circled));
                avatarViewHolder.setContentDescription(avatarPickerActivity.getString(R.string.user_image_take_photo));
            } else if (i == this.mChoosePhotoPosition) {
                avatarViewHolder.setDrawable(avatarPickerActivity.getDrawable(R.drawable.avatar_choose_photo_circled));
                avatarViewHolder.setContentDescription(avatarPickerActivity.getString(R.string.user_image_choose_photo));
            } else {
                int i3 = this.mPreselectedImageStartPosition;
                if (i >= i3) {
                    int i4 = i - i3;
                    avatarViewHolder.setSelected(i == this.mSelectedPosition);
                    avatarViewHolder.setDrawable((Drawable) ((ArrayList) this.mImageDrawables).get(i4));
                    List list = this.mImageDescriptions;
                    if (list == null || i4 >= list.size()) {
                        avatarViewHolder.setContentDescription(avatarPickerActivity.getString(R.string.default_user_icon_description));
                    } else {
                        avatarViewHolder.setContentDescription((String) this.mImageDescriptions.get(i4));
                    }
                }
            }
            AvatarPickerActivity$AvatarAdapter$$ExternalSyntheticLambda0 avatarPickerActivity$AvatarAdapter$$ExternalSyntheticLambda0 = new AvatarPickerActivity$AvatarAdapter$$ExternalSyntheticLambda0();
            avatarPickerActivity$AvatarAdapter$$ExternalSyntheticLambda0.f$0 = this;
            avatarPickerActivity$AvatarAdapter$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            avatarViewHolder.setClickListener(avatarPickerActivity$AvatarAdapter$$ExternalSyntheticLambda0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.avatar_item, viewGroup, false);
            AvatarViewHolder avatarViewHolder = new AvatarViewHolder(viewM);
            avatarViewHolder.mImageView = (ImageView) viewM.findViewById(R.id.avatar_image);
            VarHandle.storeStoreFence();
            return avatarViewHolder;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AvatarViewHolder extends RecyclerView.ViewHolder {
        public ImageView mImageView;

        public void setClickListener(View.OnClickListener onClickListener) {
            this.mImageView.setOnClickListener(onClickListener);
        }

        public void setContentDescription(String str) {
            this.mImageView.setContentDescription(str);
        }

        public void setDrawable(Drawable drawable) {
            this.mImageView.setImageDrawable(drawable);
        }

        public void setSelected(boolean z) {
            this.mImageView.setSelected(z);
        }
    }

    private String getFileAuthority() {
        String stringExtra = getIntent().getStringExtra("file_authority");
        if (stringExtra == null) {
            Log.e(getClass().getName(), "File authority must be provided");
            finish();
        }
        return stringExtra;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.mWaitingForActivityResult = false;
        AvatarPhotoController avatarPhotoController = this.mAvatarPhotoController;
        avatarPhotoController.getClass();
        if (i2 != -1) {
            return;
        }
        Uri data = (intent == null || intent.getData() == null) ? avatarPhotoController.mTakePictureUri : intent.getData();
        if (!"content".equals(data.getScheme())) {
            Log.e("AvatarPhotoController", "Invalid pictureUri scheme: " + data.getScheme());
            EventLog.writeEvent(1397638484, "172939189", -1, data.getPath());
        }
        switch (i) {
            case 1001:
                avatarPhotoController.copyAndCropPhoto(true, data);
                break;
            case 1002:
                if (!avatarPhotoController.mTakePictureUri.equals(data)) {
                    avatarPhotoController.copyAndCropPhoto(false, data);
                    break;
                } else {
                    avatarPhotoController.cropPhoto(data);
                    break;
                }
            case 1003:
                AvatarPickerActivity avatarPickerActivity = avatarPhotoController.mAvatarUi.mActivity;
                Intent intent2 = new Intent();
                intent2.setData(data);
                avatarPickerActivity.setResult(-1, intent2);
                avatarPickerActivity.finish();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0102  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r9) throws android.content.res.Resources.NotFoundException, android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.avatarpicker.AvatarPickerActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.mAdapter.mLastSelectedPosition = -1;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("awaiting_result", this.mWaitingForActivityResult);
        bundle.putInt("selected_position", this.mAdapter.mSelectedPosition);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        this.mWaitingForActivityResult = true;
        super.startActivityForResult(intent, i);
    }
}
