package androidx.car.app.model;

import android.annotation.SuppressLint;
import androidx.car.app.annotations.CarProtocol;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
/* loaded from: classes5.dex */
public final class ClickableSpan extends CarSpan {
    private final OnClickDelegate mOnClickDelegate;

    private ClickableSpan(OnClickListener onClickListener) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(onClickListener);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static ClickableSpan create(OnClickListener onClickListener) {
        Objects.requireNonNull(onClickListener);
        return new ClickableSpan(onClickListener);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickableSpan)) {
            return false;
        }
        return Boolean.valueOf(this.mOnClickDelegate == null).equals(Boolean.valueOf(((ClickableSpan) obj).mOnClickDelegate == null));
    }

    public OnClickDelegate getOnClickDelegate() {
        OnClickDelegate onClickDelegate = this.mOnClickDelegate;
        Objects.requireNonNull(onClickDelegate);
        return onClickDelegate;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mOnClickDelegate == null));
    }

    public String toString() {
        return "[clickable]";
    }

    private ClickableSpan() {
        this.mOnClickDelegate = null;
    }
}
