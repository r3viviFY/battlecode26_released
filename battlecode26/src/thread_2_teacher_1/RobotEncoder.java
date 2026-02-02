package thread_2_teacher_1;
            class RobotEncoder{
                static final double RobotEncoder_0_w_0 = 0.07944259711660727;static final double RobotEncoder_0_w_1 = 0.11594781003290769;static final double RobotEncoder_0_w_2 = -0.413146108031456;static final double RobotEncoder_0_w_3 = -0.6898034481404509;static final double RobotEncoder_0_w_4 = -0.014615190859243066;static final double RobotEncoder_0_w_5 = 0.05212789910015921;static final double RobotEncoder_0_w_6 = -0.86319640959657;static final double RobotEncoder_0_w_7 = -0.03385780789750013;static final double RobotEncoder_0_b_0 = -0.5592468596443885;static double RES276_0;
                // Flatten our input matrix as the input
                public static void activate(double RobotEncoder_input_0,double RobotEncoder_input_1,double RobotEncoder_input_2,double RobotEncoder_input_3,double RobotEncoder_input_4,double RobotEncoder_input_5,double RobotEncoder_input_6,double RobotEncoder_input_7){
                    // The compiled expression
                    double RES275_0 = (RobotEncoder_input_0 * RobotEncoder.RobotEncoder_0_w_0)+(RobotEncoder_input_1 * RobotEncoder.RobotEncoder_0_w_1)+(RobotEncoder_input_2 * RobotEncoder.RobotEncoder_0_w_2)+(RobotEncoder_input_3 * RobotEncoder.RobotEncoder_0_w_3)+(RobotEncoder_input_4 * RobotEncoder.RobotEncoder_0_w_4)+(RobotEncoder_input_5 * RobotEncoder.RobotEncoder_0_w_5)+(RobotEncoder_input_6 * RobotEncoder.RobotEncoder_0_w_6)+(RobotEncoder_input_7 * RobotEncoder.RobotEncoder_0_w_7);RobotEncoder.RES276_0 = RES275_0 + RobotEncoder.RobotEncoder_0_b_0;RobotEncoder.RES276_0 = Math.tanh(RobotEncoder.RES276_0);
                };
            }
            