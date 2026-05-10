package lab4;

public interface TabulatedFunction {
    double getLeftDomainBorder();

    double getRightDomainBorder();

    int getPointsCount();

    double getFunctionValue(double x);

    FunctionPoint getPoint(int index);

    double getPointX(int index);

    double getPointY(int index);

    void setPoint(int index, FunctionPoint point) throws InappropriateFunctionPointException;

    void setPointX(int index, double x) throws InappropriateFunctionPointException;

    void setPointY(int index, double y);

    void deletePoint(int index);

    void addPoint(FunctionPoint point) throws InappropriateFunctionPointException;
}