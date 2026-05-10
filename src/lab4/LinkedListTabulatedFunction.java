package lab4;

public class LinkedListTabulatedFunction implements TabulatedFunction {

    private static class FunctionNode {
        FunctionPoint data;
        FunctionNode prev;
        FunctionNode next;

        FunctionNode(FunctionPoint data) {
            this.data = data;
        }
    }

    private FunctionNode head;
    private int size;
    private FunctionNode tail;

    public LinkedListTabulatedFunction() {
        head = new FunctionNode(null);
        head.next = head;
        head.prev = head;
        size = 0;
        tail = null;
    }

    private FunctionNode getNodeByIndex(int index) {
        if (index < 0 || index >= size) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }

        if (index < size / 2) {
            FunctionNode p = head;
            for (int i = 0; i < index; i++) {
                p = p.next;
            }
            return p;
        } else {
            FunctionNode p = tail;
            for (int i = size - 1; i > index; --i) {
                p = p.prev;
            }
            return p;
        }
    }

    private FunctionNode addNodeToTail(FunctionPoint p) {
        FunctionNode newNode = new FunctionNode(p);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        return newNode;
    }

    private FunctionNode addNodeToHead(FunctionPoint p) {
        FunctionNode newNode = new FunctionNode(p);
        if (head == null) {
            head = tail = newNode;
        } else {
            head.prev = newNode;
            newNode.next = head;
            head = newNode;
        }
        size++;
        return newNode;
    }

    private FunctionNode addNodeByIndex(int index, FunctionPoint p) {
        FunctionNode newNode;

        if (index == 0) {
            addNodeToHead(p);
            newNode = head;
        } else if (index == size) {
            addNodeToTail(p);
            newNode = tail;
        } else {
            FunctionNode node;
            if (index < size / 2) {
                node = head;
                for (int i = 0; i < index; i++) {
                    node = node.next;
                }
            } else {
                node = tail;
                for (int i = size - 1; i > index; --i) {
                    node = node.prev;
                }
            }
            newNode = new FunctionNode(p);
            FunctionNode prevNode = node.prev;

            prevNode.next = newNode;
            newNode.prev = prevNode;
            newNode.next = node;
            node.prev = newNode;

            ++size;
        }
        return newNode;
    }

    private FunctionNode deleteNodeByIndex(int index) {
        FunctionNode deletedNode;

        if (size == 1) {
            deletedNode = head;
            head = null;
            tail = null;
        } else if (index == 0) {
            deletedNode = head;
            head = head.next;
            head.prev = null;
        } else if (index == size - 1) {
            deletedNode = tail;
            tail = tail.prev;
            tail.next = null;
        } else {
            deletedNode = head;
            if (index < size / 2) {
                for (int i = 0; i < index; i++) {
                    deletedNode = deletedNode.next;
                }
            } else {
                deletedNode = tail;
                for (int i = size - 1; i > index; --i) {
                    deletedNode = deletedNode.prev;
                }
            }

            FunctionNode prevNode = deletedNode.prev;
            FunctionNode nextNode = deletedNode.next;

            prevNode.next = nextNode;
            nextNode.prev = prevNode;
        }
        size--;
        return deletedNode;
    }

    //5 TASK
    private double leftX, rightX;

    public LinkedListTabulatedFunction(double leftX, double rightX, int pointsCount) {
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Left boarder must be less that right");
        }
        if (pointsCount < 2) {
            throw new IllegalArgumentException("Count of points must be more than two");
        }

        this.leftX = leftX;
        this.rightX = rightX;
        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; i++) {
            addNodeToTail(new FunctionPoint(leftX + i * step, 0.0));
        }
    }

    public LinkedListTabulatedFunction(double leftX, double rightX, double[] values) {
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Left boarder must be less that right");
        }
        if (values.length < 2) {
            throw new IllegalArgumentException("Count of points must be more than two");
        }

        this.leftX = leftX;
        this.rightX = rightX;
        double step = (rightX - leftX) / (values.length - 1);
        for (int i = 0; i < values.length; i++) {
            addNodeToTail(new FunctionPoint(leftX + i * step, values[i]));
        }
    }

    @Override
    public double getLeftDomainBorder() {
        return leftX;
    }

    @Override
    public double getRightDomainBorder() {
        return rightX;
    }

    @Override
    public int getPointsCount() {
        return size;
    }

    @Override
    public double getFunctionValue(double x) {
        if (x >= leftX && x <= rightX) {
            for (int i = 0; i < size - 1; i++) {
                //через next
                double x1 = getNodeByIndex(i).data.getX();
                double x2 = getNodeByIndex(i + 1).data.getX();
                if (x >= x1 && x <= x2) {
                    double y1 = getNodeByIndex(i).data.getY();
                    double y2 = getNodeByIndex(i + 1).data.getY();
                    double t = (x - x1 / (x2 - x1));
                    return y1 + t * (y2 - y1);
                }
            }
        }
        return Double.NaN;
    }

    @Override
    public FunctionPoint getPoint(int index) {
        if (index < 0 || index >= size) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        return getNodeByIndex(index).data;
        //инкапсяляиця
    }

    @Override
    public double getPointX(int index) {
        if (index < 0 || index >= size) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        return getNodeByIndex(index).data.getX();
    }

    @Override
    public double getPointY(int index) {
        if (index < 0 || index >= size) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        return getNodeByIndex(index).data.getY();
    }

    @Override
    public void setPoint(int index, FunctionPoint point) throws InappropriateFunctionPointException {
        if (index < 0 || index >= size) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }

        double newX = point.getX();
        if (index > 0 && newX <= getNodeByIndex(index - 1).data.getX()) {
            throw new InappropriateFunctionPointException("New x must be larger than previous");
        }
        if (index < size - 1 && newX > getNodeByIndex(index + 1).data.getX()) {
            throw new InappropriateFunctionPointException("New x must be less than previous");
        }
        getNodeByIndex(index).data = new FunctionPoint(point);
    }

    @Override
    public void setPointX(int index, double x) throws InappropriateFunctionPointException {
        if (index < 0 || index >= size) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        if (index > 0 && x < getNodeByIndex(index - 1).data.getX()) {
            throw new InappropriateFunctionPointException("New x must be larger than previous");
        }
        if (index < size - 1 && x > getNodeByIndex(index + 1).data.getX()) {
            throw new InappropriateFunctionPointException("New x must be less than previous");
        }
        getNodeByIndex(index).data = new FunctionPoint(x, getNodeByIndex(index).data.getY());
    }

    @Override
    public void setPointY(int index, double y) {
        if (index < 0 || index >= size) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        getNodeByIndex(index).data = new FunctionPoint(getNodeByIndex(index).data.getX(), y);
    }

    @Override
    public void deletePoint(int index) {
        if (index < 0 || index >= size) {
            throw new FunctionPointIndexOutOfBoundsException("Index out of range");
        }
        if (size < 3) {
            throw new IllegalArgumentException("I'ts impossible to delete point: min 2 points required");
        }

        deleteNodeByIndex(index);

        if (index == 0) leftX = getNodeByIndex(0).data.getX();
        if (index == size - 1) rightX = getNodeByIndex(size - 1).data.getX();
    }

    @Override
    public void addPoint(FunctionPoint point) throws InappropriateFunctionPointException {
        double newX = point.getX();
        int pos = 0;

        while (pos < size && getNodeByIndex(pos).data.getX() < newX) {
            pos++;
        }

        if (pos < size && getNodeByIndex(pos).data.getX() == newX) {
            throw new InappropriateFunctionPointException("X is already there");
        }
        addNodeByIndex(pos, new FunctionPoint(point));
        if (pos == 0) leftX = newX;
        if (pos == size - 1) rightX = newX;
    }
}