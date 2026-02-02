const { ConvolutionLayer3D } = require("./network_generator/layers/convolution");
const { DenseLayer } = require("./network_generator/layers/dense");
const { LSTMLayer } = require("./network_generator/layers/lstm");
const { ReshapeLayer } = require("./network_generator/layers/reshape");
const { MiSH } = require("./network_generator/sequences/mish");
const { Sigmoid } = require("./network_generator/sequences/sigmoid");
const { SigmoidScaled } = require("./network_generator/sequences/sigmoidScaled");
const { Tanh } = require("./network_generator/sequences/tanh");
module.exports = {
    models: [{
        name: "PositionEncoder",
        input: {
            dimensions: [1,2]
        },
        layers:{
            output: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [2,1],
                    activationFunction: Tanh
                }
            }
        }
    },{
        name: "TileHeuristic",
        input: {
            dimensions: [1, 2]
        },
        layers:{
            first: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [2,5],
                    activationFunction: MiSH
                }
            },
            hidden2: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [5,5],
                    activationFunction: MiSH
                }
            },
            output: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [5,1],
                }
            }
        }
    },{
        name: "RobotHeuristic",
        input: {
            dimensions: [1, 2]
        },
        layers:{
            first: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [2,5],
                    activationFunction: MiSH
                }
            },
            hidden2: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [5,5],
                    activationFunction: MiSH
                }
            },
            output: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [5,1],
                }
            }
        }
    },{
        name: "ActionNetwork",
        input: {
            dimensions: [1, 6],
        },
        layers: {
            first: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            hidden: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            hidden2: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            hidden3: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            hidden4: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            output: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,1],
                    activationFunction: SigmoidScaled
                }
            }
        }
    },{
        name: "MovementNetwork",
        input: {
            dimensions: [
                1,6
            ]
        },
        layers:{
            first: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            hidden: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            hidden2: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            hidden3: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            hidden4: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,6],
                    activationFunction: MiSH
                }
            },
            output: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6,1],
                    activationFunction: SigmoidScaled
                }
            }
        }
    },{
        name: "SqueakEncoder",
        input: {
            dimensions: [1, 5]
        },
        layers: {
            first: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [5,3],
                    activationFunction: MiSH
                }
            },
            second: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [3,3],
                    activationFunction: MiSH
                }
            },
            output: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [3,1],
                    activationFunction: Tanh
                }
            }
        }
    },
        {
        name: "TurnEncoder",
        input: {
            dimensions: [1, 8]
        },
        layers: {
            first: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [8, 4],
                    activationFunction: MiSH
                },
            },
            second: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [4,4],
                    activationFunction:MiSH
                }
            },
            output: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [4,1],
                    activationFunction: SigmoidScaled
                }
            }
        }
    },
    {
        name: "RobotEncoder",
        input: {
            dimensions: [1, 8]
        },
        layers: {
            output: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [8, 1],
                    activationFunction: Tanh
                }
            }
        }
    },
    {
        name: "MapConvolutionEncoder",
        input: {
            dimensions: [1, 9, 9]
        },
        layers: {
            output: {
                type: ConvolutionLayer3D,
                parameters: {
                    kernelDimensions: [1, 3, 3],
                    activationFunction: MiSH
                }
            }
        }
    },
    {
        name: "MainEncoder",
        input: {
            dimensions: [17,5]
        },
        layers: {
            compression: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [5, 1],
                    activationFunction: MiSH
                }
            },
            first: {
                type: LSTMLayer,
                parameters: {
                    weightDimensions: [9, 17],
                }
            },
            bottleneck: {
                type: LSTMLayer,
                parameters: {
                    weightDimensions: [6, 9]
                }
            },
            reshape: {
                type: ReshapeLayer,
                parameters: {
                    newDimensions: [1,6]
                }
            },
            output: {
                type: DenseLayer,
                parameters: {
                    weightDimensions: [6, 5]
                }
            }
            
        }
    }
    ]
}