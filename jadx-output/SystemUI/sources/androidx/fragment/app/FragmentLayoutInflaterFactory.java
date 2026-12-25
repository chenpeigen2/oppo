package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.fragment.R$styleable;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {
    public FragmentManagerImpl mFragmentManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.fragment.app.FragmentLayoutInflaterFactory$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ FragmentLayoutInflaterFactory this$0;
        public /* synthetic */ FragmentStateManager val$fragmentStateManager;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            Fragment fragment = this.val$fragmentStateManager.getFragment();
            this.val$fragmentStateManager.moveToExpectedState();
            SpecialEffectsController.getOrCreateController((ViewGroup) fragment.mView.getParent(), this.this$0.mFragmentManager).forceCompleteAllOperations();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        FragmentStateManager fragmentStateManagerCreateOrGetFragmentStateManager;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.mFragmentManager);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Fragment);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(FragmentFactory.loadClass(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentFindFragmentById = resourceId != -1 ? this.mFragmentManager.findFragmentById(resourceId) : null;
                    if (fragmentFindFragmentById == null && string != null) {
                        fragmentFindFragmentById = this.mFragmentManager.findFragmentByTag(string);
                    }
                    if (fragmentFindFragmentById == null && id != -1) {
                        fragmentFindFragmentById = this.mFragmentManager.findFragmentById(id);
                    }
                    if (fragmentFindFragmentById == null) {
                        FragmentFactory fragmentFactory = this.mFragmentManager.getFragmentFactory();
                        context.getClassLoader();
                        fragmentFindFragmentById = fragmentFactory.instantiate(attributeValue);
                        fragmentFindFragmentById.mFromLayout = true;
                        fragmentFindFragmentById.mFragmentId = resourceId != 0 ? resourceId : id;
                        fragmentFindFragmentById.mContainerId = id;
                        fragmentFindFragmentById.mTag = string;
                        fragmentFindFragmentById.mInLayout = true;
                        FragmentManagerImpl fragmentManagerImpl = this.mFragmentManager;
                        fragmentFindFragmentById.mFragmentManager = fragmentManagerImpl;
                        fragmentFindFragmentById.mHost = fragmentManagerImpl.getHost();
                        fragmentFindFragmentById.onInflate(this.mFragmentManager.getHost().getContext(), attributeSet, fragmentFindFragmentById.mSavedFragmentState);
                        fragmentStateManagerCreateOrGetFragmentStateManager = this.mFragmentManager.addFragment(fragmentFindFragmentById);
                        if (FragmentManager.isLoggingEnabled(2)) {
                            fragmentFindFragmentById.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (fragmentFindFragmentById.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        fragmentFindFragmentById.mInLayout = true;
                        FragmentManagerImpl fragmentManagerImpl2 = this.mFragmentManager;
                        fragmentFindFragmentById.mFragmentManager = fragmentManagerImpl2;
                        fragmentFindFragmentById.mHost = fragmentManagerImpl2.getHost();
                        fragmentFindFragmentById.onInflate(this.mFragmentManager.getHost().getContext(), attributeSet, fragmentFindFragmentById.mSavedFragmentState);
                        fragmentStateManagerCreateOrGetFragmentStateManager = this.mFragmentManager.createOrGetFragmentStateManager(fragmentFindFragmentById);
                        if (FragmentManager.isLoggingEnabled(2)) {
                            fragmentFindFragmentById.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    FragmentStrictMode.onFragmentTagUsage(fragmentFindFragmentById, viewGroup);
                    fragmentFindFragmentById.mContainer = viewGroup;
                    fragmentStateManagerCreateOrGetFragmentStateManager.moveToExpectedState();
                    fragmentStateManagerCreateOrGetFragmentStateManager.ensureInflatedView();
                    View view2 = fragmentFindFragmentById.mView;
                    if (view2 == null) {
                        Path$$ExternalSyntheticBUOutline0.m$1(Bundler$$ExternalSyntheticOutline0.m("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragmentFindFragmentById.mView.getTag() == null) {
                        fragmentFindFragmentById.mView.setTag(string);
                    }
                    View view3 = fragmentFindFragmentById.mView;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = this;
                    anonymousClass1.val$fragmentStateManager = fragmentStateManagerCreateOrGetFragmentStateManager;
                    VarHandle.storeStoreFence();
                    view3.addOnAttachStateChangeListener(anonymousClass1);
                    return fragmentFindFragmentById.mView;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
