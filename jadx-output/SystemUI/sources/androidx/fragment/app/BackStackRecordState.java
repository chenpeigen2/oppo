package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new AnonymousClass1();
    public int mBreadCrumbShortTitleRes;
    public CharSequence mBreadCrumbShortTitleText;
    public int mBreadCrumbTitleRes;
    public CharSequence mBreadCrumbTitleText;
    public int[] mCurrentMaxLifecycleStates;
    public ArrayList mFragmentWhos;
    public int mIndex;
    public String mName;
    public int[] mOldMaxLifecycleStates;
    public int[] mOps;
    public boolean mReorderingAllowed;
    public ArrayList mSharedElementSourceNames;
    public ArrayList mSharedElementTargetNames;
    public int mTransition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.fragment.app.BackStackRecordState$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            BackStackRecordState backStackRecordState = new BackStackRecordState();
            backStackRecordState.mOps = parcel.createIntArray();
            backStackRecordState.mFragmentWhos = parcel.createStringArrayList();
            backStackRecordState.mOldMaxLifecycleStates = parcel.createIntArray();
            backStackRecordState.mCurrentMaxLifecycleStates = parcel.createIntArray();
            backStackRecordState.mTransition = parcel.readInt();
            backStackRecordState.mName = parcel.readString();
            backStackRecordState.mIndex = parcel.readInt();
            backStackRecordState.mBreadCrumbTitleRes = parcel.readInt();
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            backStackRecordState.mBreadCrumbTitleText = (CharSequence) creator.createFromParcel(parcel);
            backStackRecordState.mBreadCrumbShortTitleRes = parcel.readInt();
            backStackRecordState.mBreadCrumbShortTitleText = (CharSequence) creator.createFromParcel(parcel);
            backStackRecordState.mSharedElementSourceNames = parcel.createStringArrayList();
            backStackRecordState.mSharedElementTargetNames = parcel.createStringArrayList();
            backStackRecordState.mReorderingAllowed = parcel.readInt() != 0;
            VarHandle.storeStoreFence();
            return backStackRecordState;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new BackStackRecordState[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.mOps);
        parcel.writeStringList(this.mFragmentWhos);
        parcel.writeIntArray(this.mOldMaxLifecycleStates);
        parcel.writeIntArray(this.mCurrentMaxLifecycleStates);
        parcel.writeInt(this.mTransition);
        parcel.writeString(this.mName);
        parcel.writeInt(this.mIndex);
        parcel.writeInt(this.mBreadCrumbTitleRes);
        TextUtils.writeToParcel(this.mBreadCrumbTitleText, parcel, 0);
        parcel.writeInt(this.mBreadCrumbShortTitleRes);
        TextUtils.writeToParcel(this.mBreadCrumbShortTitleText, parcel, 0);
        parcel.writeStringList(this.mSharedElementSourceNames);
        parcel.writeStringList(this.mSharedElementTargetNames);
        parcel.writeInt(this.mReorderingAllowed ? 1 : 0);
    }
}
