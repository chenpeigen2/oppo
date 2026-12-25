package androidx.car.app.model.constraints;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarColor;
import androidx.car.app.model.CarText;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActionsConstraints {
    public static final ActionsConstraints ACTIONS_CONSTRAINTS_HEADER;
    public static final ActionsConstraints ACTIONS_CONSTRAINTS_SIMPLE;
    public Set mAllowedActionTypes;
    public Set mDisallowedActionTypes;
    public int mMaxActions;
    public int mMaxCustomTitles;
    public int mMaxPrimaryActions;
    public boolean mOnClickListenerAllowed;
    public boolean mRequireActionBackgroundColor;
    public boolean mRequireActionIcons;
    public Set mRequiredActionTypes;
    public boolean mRestrictBackgroundColorToPrimaryAction;
    public CarTextConstraints mTitleTextConstraints;

    static {
        ActionsConstraints actionsConstraintsBuild = new Builder().setMaxActions(1).setRequireActionIcons(true).setOnClickListenerAllowed(false).build();
        ACTIONS_CONSTRAINTS_HEADER = actionsConstraintsBuild;
        new Builder().setMaxActions(2).setRequireActionIcons(true).setOnClickListenerAllowed(true).build();
        ActionsConstraints actionsConstraintsBuild2 = new Builder().setTitleTextConstraints(CarTextConstraints.CONSERVATIVE).setMaxActions(2).build();
        Builder builder = new Builder(actionsConstraintsBuild2);
        CarTextConstraints carTextConstraints = CarTextConstraints.COLOR_ONLY;
        builder.setTitleTextConstraints(carTextConstraints).setMaxCustomTitles(2).setOnClickListenerAllowed(true).build();
        new Builder(actionsConstraintsBuild2).setTitleTextConstraints(carTextConstraints).setMaxCustomTitles(2).setMaxPrimaryActions(1).setOnClickListenerAllowed(true).build();
        ACTIONS_CONSTRAINTS_SIMPLE = new Builder(actionsConstraintsBuild2).setMaxCustomTitles(1).setTitleTextConstraints(CarTextConstraints.TEXT_ONLY).setOnClickListenerAllowed(true).setRestrictBackgroundColorToPrimaryAction(true).build();
        new Builder(actionsConstraintsBuild2).setMaxActions(4).setMaxCustomTitles(4).setMaxPrimaryActions(1).setTitleTextConstraints(CarTextConstraints.TEXT_AND_ICON).setOnClickListenerAllowed(true).setRestrictBackgroundColorToPrimaryAction(true).build();
        new Builder(actionsConstraintsBuild2).setMaxActions(4).setMaxPrimaryActions(1).setOnClickListenerAllowed(true).setRestrictBackgroundColorToPrimaryAction(true).build();
        Builder maxPrimaryActions = new Builder().setMaxActions(2).setMaxCustomTitles(2).setMaxPrimaryActions(1);
        maxPrimaryActions.addAllowedActionType(1);
        maxPrimaryActions.addAllowedActionType(Action.TYPE_MEDIA_PLAYBACK);
        maxPrimaryActions.setOnClickListenerAllowed(true).build();
        Builder maxCustomTitles = new Builder().setMaxActions(1).setMaxCustomTitles(1);
        maxCustomTitles.addAllowedActionType(1);
        maxCustomTitles.setRequireActionIcons(true).setOnClickListenerAllowed(true).build();
        Builder maxActions = new Builder().setMaxActions(2);
        maxActions.addAllowedActionType(1);
        maxActions.addAllowedActionType(Action.TYPE_COMPOSE_MESSAGE);
        maxActions.addAllowedActionType(Action.TYPE_MEDIA_PLAYBACK);
        maxActions.setRequireActionIcons(true).setRequireActionBackgroundColor(true).setOnClickListenerAllowed(true).build();
        Builder builder2 = new Builder(actionsConstraintsBuild);
        builder2.mRequiredActionTypes.add(Integer.valueOf(Action.TYPE_APP_ICON));
        builder2.build();
        Builder builder3 = new Builder(actionsConstraintsBuild);
        builder3.addAllowedActionType(Action.TYPE_APP_ICON);
        builder3.addAllowedActionType(Action.TYPE_BACK);
        builder3.addAllowedActionType(1);
        builder3.build();
        Builder builder4 = new Builder();
        builder4.addAllowedActionType(1);
        builder4.setRequireActionIcons(true).setMaxActions(5).setMaxCustomTitles(0).setMaxPrimaryActions(1).setOnClickListenerAllowed(true).build();
        Builder builder5 = new Builder(actionsConstraintsBuild);
        builder5.addAllowedActionType(Action.TYPE_APP_ICON);
        builder5.addAllowedActionType(Action.TYPE_BACK);
        builder5.build();
        Builder requireActionIcons = new Builder().setMaxActions(1).setOnClickListenerAllowed(true).setRequireActionIcons(true);
        requireActionIcons.addAllowedActionType(1);
        requireActionIcons.setMaxCustomTitles(0).build();
    }

    public Set<Integer> getAllowedActionTypes() {
        return this.mAllowedActionTypes;
    }

    public Set<Integer> getDisallowedActionTypes() {
        return this.mDisallowedActionTypes;
    }

    public int getMaxActions() {
        return this.mMaxActions;
    }

    public int getMaxCustomTitles() {
        return this.mMaxCustomTitles;
    }

    public int getMaxPrimaryActions() {
        return this.mMaxPrimaryActions;
    }

    public Set<Integer> getRequiredActionTypes() {
        return this.mRequiredActionTypes;
    }

    public CarTextConstraints getTitleTextConstraints() {
        return this.mTitleTextConstraints;
    }

    public final void validateOrThrow(List list) {
        boolean z = this.mRequireActionBackgroundColor;
        int i = this.mMaxActions;
        int i2 = this.mMaxPrimaryActions;
        int i3 = this.mMaxCustomTitles;
        Set hashSet = this.mRequiredActionTypes.isEmpty() ? Collections.EMPTY_SET : new HashSet(this.mRequiredActionTypes);
        Iterator it = list.iterator();
        int i4 = i;
        int i5 = i2;
        int i6 = i3;
        while (it.hasNext()) {
            Action action = (Action) it.next();
            if (!this.mDisallowedActionTypes.isEmpty() && this.mDisallowedActionTypes.contains(Integer.valueOf(action.getType()))) {
                throw new IllegalArgumentException(Action.typeToString(action.getType()) + " is disallowed");
            }
            if (!this.mAllowedActionTypes.isEmpty() && !this.mAllowedActionTypes.contains(Integer.valueOf(action.getType()))) {
                throw new IllegalArgumentException(Action.typeToString(action.getType()) + " is not allowed");
            }
            hashSet.remove(Integer.valueOf(action.getType()));
            CarText title = action.getTitle();
            if (title != null && !title.isEmpty()) {
                i6--;
                if (i6 < 0) {
                    Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i3, "Action list exceeded max number of ", " actions with custom titles"));
                    return;
                }
                this.mTitleTextConstraints.validateOrThrow(title);
            }
            i4--;
            if (i4 < 0) {
                Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Action list exceeded max number of ", " actions"));
                return;
            }
            if ((action.getFlags() & 1) != 0 && i5 - 1 < 0) {
                Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i2, "Action list exceeded max number of ", " primary actions"));
                return;
            }
            if (this.mRequireActionIcons && action.getIcon() == null && !action.isStandard()) {
                Path$$ExternalSyntheticBUOutline0.m("Non-standard actions without an icon are disallowed");
                return;
            }
            if (z && ((action.getBackgroundColor() == null || CarColor.DEFAULT.equals(action.getBackgroundColor())) && !action.isStandard())) {
                Path$$ExternalSyntheticBUOutline0.m("Non-standard actions without a background color are disallowed");
                return;
            }
            if (!z && !CarColor.DEFAULT.equals(action.getBackgroundColor()) && this.mRestrictBackgroundColorToPrimaryAction && (action.getFlags() & 1) == 0) {
                Path$$ExternalSyntheticBUOutline0.m("Background color can only be set for primary actions");
                return;
            } else if (!this.mOnClickListenerAllowed && action.getOnClickDelegate() != null && !action.isStandard()) {
                Path$$ExternalSyntheticBUOutline0.m("Setting a click listener for a custom action is disallowed");
                return;
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            sb.append(Action.typeToString(((Integer) it2.next()).intValue()));
            sb.append(",");
        }
        Gson$$ExternalSyntheticBUOutline0.m(sb, "Missing required action types: ");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public final Set mAllowedActionTypes;
        public final Set mDisallowedActionTypes;
        public int mMaxActions;
        public int mMaxCustomTitles;
        public int mMaxPrimaryActions;
        public boolean mOnClickListenerAllowed;
        public boolean mRequireActionBackgroundColor;
        public boolean mRequireActionIcons;
        public final Set mRequiredActionTypes;
        public boolean mRestrictBackgroundColorToPrimaryAction;
        public CarTextConstraints mTitleTextConstraints;

        public Builder(ActionsConstraints actionsConstraints) {
            HashSet hashSet = new HashSet();
            this.mRequiredActionTypes = hashSet;
            HashSet hashSet2 = new HashSet();
            this.mDisallowedActionTypes = hashSet2;
            HashSet hashSet3 = new HashSet();
            this.mAllowedActionTypes = hashSet3;
            this.mMaxActions = Integer.MAX_VALUE;
            this.mMaxPrimaryActions = 0;
            this.mRestrictBackgroundColorToPrimaryAction = false;
            this.mTitleTextConstraints = CarTextConstraints.UNCONSTRAINED;
            this.mMaxActions = actionsConstraints.getMaxActions();
            this.mMaxPrimaryActions = actionsConstraints.getMaxPrimaryActions();
            this.mMaxCustomTitles = actionsConstraints.getMaxCustomTitles();
            this.mTitleTextConstraints = actionsConstraints.getTitleTextConstraints();
            hashSet.addAll(actionsConstraints.getRequiredActionTypes());
            hashSet2.addAll(actionsConstraints.getDisallowedActionTypes());
            hashSet3.addAll(actionsConstraints.getAllowedActionTypes());
            this.mRequireActionIcons = actionsConstraints.mRequireActionIcons;
            this.mRequireActionBackgroundColor = actionsConstraints.mRequireActionBackgroundColor;
            this.mOnClickListenerAllowed = actionsConstraints.mOnClickListenerAllowed;
            this.mRestrictBackgroundColorToPrimaryAction = actionsConstraints.mRestrictBackgroundColorToPrimaryAction;
        }

        public final void addAllowedActionType(int i) {
            this.mAllowedActionTypes.add(Integer.valueOf(i));
        }

        public final ActionsConstraints build() {
            ActionsConstraints actionsConstraints = new ActionsConstraints();
            int i = this.mMaxActions;
            actionsConstraints.mMaxActions = i;
            actionsConstraints.mMaxPrimaryActions = this.mMaxPrimaryActions;
            actionsConstraints.mMaxCustomTitles = this.mMaxCustomTitles;
            actionsConstraints.mTitleTextConstraints = this.mTitleTextConstraints;
            actionsConstraints.mRequireActionIcons = this.mRequireActionIcons;
            actionsConstraints.mRequireActionBackgroundColor = this.mRequireActionBackgroundColor;
            actionsConstraints.mOnClickListenerAllowed = this.mOnClickListenerAllowed;
            actionsConstraints.mRestrictBackgroundColorToPrimaryAction = this.mRestrictBackgroundColorToPrimaryAction;
            HashSet hashSet = new HashSet(this.mRequiredActionTypes);
            actionsConstraints.mRequiredActionTypes = hashSet;
            HashSet hashSet2 = new HashSet(this.mAllowedActionTypes);
            actionsConstraints.mAllowedActionTypes = hashSet2;
            HashSet hashSet3 = new HashSet(this.mDisallowedActionTypes);
            hashSet3.retainAll(hashSet);
            if (!hashSet3.isEmpty()) {
                Path$$ExternalSyntheticBUOutline0.m("Disallowed action types cannot also be in the required set");
                return null;
            }
            if (!this.mDisallowedActionTypes.isEmpty() && !hashSet2.isEmpty()) {
                Path$$ExternalSyntheticBUOutline0.m("Both disallowed and allowed action type set cannot be defined.");
                return null;
            }
            actionsConstraints.mDisallowedActionTypes = new HashSet(this.mDisallowedActionTypes);
            if (hashSet.size() <= i) {
                VarHandle.storeStoreFence();
                return actionsConstraints;
            }
            Path$$ExternalSyntheticBUOutline0.m("Required action types exceeded max allowed actions");
            return null;
        }

        public Builder setMaxActions(int i) {
            this.mMaxActions = i;
            return this;
        }

        public Builder setMaxCustomTitles(int i) {
            this.mMaxCustomTitles = i;
            return this;
        }

        public Builder setMaxPrimaryActions(int i) {
            this.mMaxPrimaryActions = i;
            return this;
        }

        public Builder setOnClickListenerAllowed(boolean z) {
            this.mOnClickListenerAllowed = z;
            return this;
        }

        public Builder setRequireActionBackgroundColor(boolean z) {
            this.mRequireActionBackgroundColor = z;
            return this;
        }

        public Builder setRequireActionIcons(boolean z) {
            this.mRequireActionIcons = z;
            return this;
        }

        public Builder setRestrictBackgroundColorToPrimaryAction(boolean z) {
            this.mRestrictBackgroundColorToPrimaryAction = z;
            return this;
        }

        public Builder setTitleTextConstraints(CarTextConstraints carTextConstraints) {
            this.mTitleTextConstraints = carTextConstraints;
            return this;
        }

        public Builder() {
            this.mRequiredActionTypes = new HashSet();
            this.mDisallowedActionTypes = new HashSet();
            this.mAllowedActionTypes = new HashSet();
            this.mMaxActions = Integer.MAX_VALUE;
            this.mMaxPrimaryActions = 0;
            this.mRestrictBackgroundColorToPrimaryAction = false;
            this.mTitleTextConstraints = CarTextConstraints.UNCONSTRAINED;
        }
    }
}
