public enum LoanStatus {
    ONGOING,
    RETURNED,
    LATE;

    public boolean canTransitionTo(LoanStatus from, LoanStatus to) {
        switch (from) {
            case ONGOING:
                return to == LoanStatus.RETURNED || to == LoanStatus.LATE;
            case LATE:
                return to == LoanStatus.RETURNED;
            case RETURNED:
                return false;
            default:
                return false;
        }
    }

    public boolean isActive() {
        return this == ONGOING || this == LATE;
    }
}
